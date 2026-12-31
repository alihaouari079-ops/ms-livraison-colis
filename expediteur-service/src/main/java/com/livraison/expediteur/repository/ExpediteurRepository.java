package com.livraison.expediteur.repository;

import com.livraison.expediteur.entities.Expediteur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpediteurRepository extends JpaRepository<Expediteur, Long> {

    boolean existsByEmail(String email);
}