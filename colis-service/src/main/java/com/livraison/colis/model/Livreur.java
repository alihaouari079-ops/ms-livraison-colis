package com.livraison.colis.model;

import lombok.*;

import java.util.List;

// Réponse reçue de livreur-service (ce n'est pas une table)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Livreur {
    private Long id;
    private String nom;
    private String prenom;
    private String telephone;
    private boolean disponible;
    private List<String> zones;
}