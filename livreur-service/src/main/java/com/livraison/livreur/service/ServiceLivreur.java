package com.livraison.livreur.service;

import com.livraison.livreur.dto.LivreurDTO;
import com.livraison.livreur.entities.Livreur;
import com.livraison.livreur.entities.Zone;
import com.livraison.livreur.mapper.LivreurMapper;
import com.livraison.livreur.repository.LivreurRepository;
import com.livraison.livreur.repository.ZoneRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor // injection des dépendances par constructeur
@Transactional(readOnly = true)
public class ServiceLivreur implements IServiceLivreur {

    private final LivreurRepository livreurRepository;
    private final ZoneRepository zoneRepository;
    private final LivreurMapper mapper;

    @Override
    public Page<LivreurDTO> getAllLivreurs(int page, int size) {
        return livreurRepository
                .findAll(PageRequest.of(page, size, Sort.by("id").ascending()))
                .map(mapper::toDTO);
    }

    @Override
    public LivreurDTO getLivreurById(Long id) {
        return mapper.toDTO(chercherLivreur(id));
    }

    @Override
    public List<LivreurDTO> getLivreursByZone(String nomZone) {
        chercherZone(nomZone); // erreur 404 si la zone n'existe pas
        return mapper.toDTOList(livreurRepository.findByZones_Nom(nomZone));
    }

    // Tout réussit ou tout est annulé
    @Override
    @Transactional
    public LivreurDTO addLivreur(LivreurDTO dto) {
        if (livreurRepository.existsByTelephone(dto.getTelephone())) {
            throw new IllegalStateException("Un livreur a déjà ce téléphone");
        }
        Livreur livreur = mapper.toEntity(dto);
        for (String nomZone : dto.getZones()) {
            livreur.getZones().add(chercherZone(nomZone));
        }
        return mapper.toDTO(livreurRepository.save(livreur));
    }

    @Override
    @Transactional
    public LivreurDTO addZoneToLivreur(Long livreurId, String nomZone) {
        Livreur livreur = chercherLivreur(livreurId);
        Zone zone = chercherZone(nomZone);
        if (livreur.getZones().contains(zone)) {
            throw new IllegalStateException("Le livreur couvre déjà cette zone");
        }
        livreur.getZones().add(zone);
        return mapper.toDTO(livreur);
    }

    private Livreur chercherLivreur(Long id) {
        return livreurRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livreur introuvable : " + id));
    }

    private Zone chercherZone(String nom) {
        return zoneRepository.findByNom(nom)
                .orElseThrow(() -> new EntityNotFoundException("Zone introuvable : " + nom));
    }
}