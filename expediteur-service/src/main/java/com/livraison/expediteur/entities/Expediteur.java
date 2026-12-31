package com.livraison.expediteur.entities;

import jakarta.persistence.*;
import lombok.*;

// Le client qui envoie des colis
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Expediteur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String telephone;

    @Column(nullable = false)
    private String adresse;
}