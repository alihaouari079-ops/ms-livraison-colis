package com.livraison.colis.model;

import lombok.*;

// Réponse reçue de expediteur-service (ce n'est pas une table)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Expediteur {
    private Long id;
    private String nom;
    private String email;
    private String telephone;
    private String adresse;
}