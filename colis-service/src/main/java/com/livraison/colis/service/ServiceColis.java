package com.livraison.colis.service;

import com.livraison.colis.clients.ExpediteurRestClient;
import com.livraison.colis.clients.LivreurRestClient;
import com.livraison.colis.config.RabbitConfig;
import com.livraison.colis.entities.Colis;
import com.livraison.colis.entities.StatutColis;
import com.livraison.colis.event.ColisEvent;
import com.livraison.colis.model.Expediteur;
import com.livraison.colis.model.Livreur;
import com.livraison.colis.repository.ColisRepository;
import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ServiceColis implements IServiceColis {

    private final ColisRepository colisRepository;
    private final ExpediteurRestClient expediteurRestClient;
    private final LivreurRestClient livreurRestClient;
    private final RabbitTemplate rabbitTemplate;

    @Override
    public List<Colis> getAllColis() {
        List<Colis> liste = colisRepository.findAll();
        liste.forEach(this::ajouterDetails);
        return liste;
    }

    @Override
    public List<Colis> getColisByStatut(StatutColis statut) {
        List<Colis> liste = colisRepository.findByStatut(statut);
        liste.forEach(this::ajouterDetails);
        return liste;
    }

    @Override
    public Colis getColisById(Long id) {
        return ajouterDetails(chercherColis(id));
    }

    @Override
    public Colis suivreColis(String codeSuivi) {
        Colis colis = colisRepository.findByCodeSuivi(codeSuivi)
                .orElseThrow(() -> new EntityNotFoundException("Aucun colis avec le code " + codeSuivi));
        return ajouterDetails(colis);
    }

    @Override
    @Transactional
    public Colis addColis(Colis colis) {
        // 1. Appels synchrones : l'expéditeur et le livreur existent-ils ?
        ajouterDetails(colis);

        // 2. Règles métier sur le livreur
        Livreur livreur = colis.getLivreur();
        if (!livreur.isDisponible()) {
            throw new IllegalStateException("Ce livreur n'est pas disponible");
        }
        if (!livreur.getZones().contains(colis.getZone())) {
            throw new IllegalStateException("Ce livreur ne couvre pas la zone " + colis.getZone());
        }

        // 3. Valeurs choisies par le système, pas par le client
        colis.setId(null);
        colis.setCodeSuivi(null);
        colis.setStatut(StatutColis.CREE);
        colis.setDateCreation(LocalDateTime.now());
        Colis enregistre = colisRepository.save(colis);

        // 4. Code de suivi construit avec l'année et l'id (ex : COL-2026-0001)
        enregistre.setCodeSuivi(String.format("COL-%d-%04d",
                enregistre.getDateCreation().getYear(), enregistre.getId()));

        // 5. Message asynchrone : on n'attend pas l'envoi de l'email
        publier(enregistre, RabbitConfig.ROUTING_KEY_CREE);
        return enregistre;
    }

    @Override
    @Transactional
    public Colis changerStatut(Long id, StatutColis nouveauStatut) {
        Colis colis = chercherColis(id);
        if (!changementAutorise(colis.getStatut(), nouveauStatut)) {
            throw new IllegalStateException(
                    "Changement interdit : " + colis.getStatut() + " -> " + nouveauStatut);
        }
        colis.setStatut(nouveauStatut);
        ajouterDetails(colis);
        publier(colis, RabbitConfig.ROUTING_KEY_STATUT);
        return colis;
    }

    // CREE -> EN_COURS -> LIVRE ou RETOURNE, sans sauter d'étape
    private boolean changementAutorise(StatutColis ancien, StatutColis nouveau) {
        return switch (ancien) {
            case CREE -> nouveau == StatutColis.EN_COURS;
            case EN_COURS -> nouveau == StatutColis.LIVRE || nouveau == StatutColis.RETOURNE;
            case LIVRE, RETOURNE -> false;
        };
    }

    // Le producteur : envoie le message à l'échangeur RabbitMQ
    private void publier(Colis colis, String routingKey) {
        ColisEvent event = new ColisEvent(
                colis.getCodeSuivi(),
                colis.getDescription(),
                colis.getStatut().name(),
                colis.getExpediteur().getNom(),
                colis.getExpediteur().getEmail(),
                colis.getLivreur().getPrenom() + " " + colis.getLivreur().getNom(),
                colis.getZone());
        try {
            rabbitTemplate.convertAndSend(RabbitConfig.COLIS_EXCHANGE, routingKey, event);
        } catch (AmqpException e) {
            // Si RabbitMQ est arrêté, le colis est quand même enregistré
            log.warn("Notification non envoyée pour {} : {}", colis.getCodeSuivi(), e.getMessage());
        }
    }

    private Colis chercherColis(Long id) {
        return colisRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Colis introuvable : " + id));
    }

    // Demande les détails aux deux autres microservices avec OpenFeign
    private Colis ajouterDetails(Colis colis) {
        colis.setExpediteur(chercherExpediteur(colis.getExpediteurId()));
        colis.setLivreur(chercherLivreur(colis.getLivreurId()));
        return colis;
    }

    private Expediteur chercherExpediteur(Long id) {
        try {
            return expediteurRestClient.getExpediteurById(id);
        } catch (FeignException.NotFound e) {
            throw new EntityNotFoundException("Expéditeur introuvable : " + id);
        }
    }

    private Livreur chercherLivreur(Long id) {
        try {
            return livreurRestClient.getLivreurById(id);
        } catch (FeignException.NotFound e) {
            throw new EntityNotFoundException("Livreur introuvable : " + id);
        }
    }
}
