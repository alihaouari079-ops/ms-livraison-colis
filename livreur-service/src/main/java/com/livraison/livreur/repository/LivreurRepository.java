package com.livraison.livreur.repository;

import com.livraison.livreur.entities.Livreur;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LivreurRepository extends JpaRepository<Livreur, Long> {

    // Charge le livreur et ses zones en une seule requête (évite le problème N+1)
    @Override
    @EntityGraph(attributePaths = "zones")
    Optional<Livreur> findById(Long id);

    // Requêtes dérivées : Spring écrit le SQL à partir du nom de la méthode
    boolean existsByTelephone(String telephone);

    List<Livreur> findByZones_Nom(String nom);
}