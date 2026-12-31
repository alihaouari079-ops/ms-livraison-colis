package com.livraison.colis.repository;

import com.livraison.colis.entities.Colis;
import com.livraison.colis.entities.StatutColis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ColisRepository extends JpaRepository<Colis, Long> {

    Optional<Colis> findByCodeSuivi(String codeSuivi);

    List<Colis> findByStatut(StatutColis statut);
}