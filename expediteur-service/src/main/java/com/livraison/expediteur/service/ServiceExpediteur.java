package com.livraison.expediteur.service;

import com.livraison.expediteur.entities.Expediteur;
import com.livraison.expediteur.repository.ExpediteurRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceExpediteur implements IServiceExpediteur {

    private final ExpediteurRepository expediteurRepository;

    @Override
    public List<Expediteur> getAllExpediteurs() {
        return expediteurRepository.findAll();
    }

    @Override
    public Expediteur getExpediteurById(Long id) {
        return expediteurRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Expéditeur introuvable : " + id));
    }

    @Override
    @Transactional
    public Expediteur addExpediteur(Expediteur expediteur) {
        // Règle métier : un email ne peut appartenir qu'à un seul expéditeur
        if (expediteurRepository.existsByEmail(expediteur.getEmail())) {
            throw new IllegalStateException("Cet email est déjà utilisé");
        }
        expediteur.setId(null); // l'id est toujours choisi par la base
        return expediteurRepository.save(expediteur);
    }
}