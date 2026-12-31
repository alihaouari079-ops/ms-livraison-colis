package com.livraison.livreur.entities;

import jakarta.persistence.*;
import lombok.*;

// Zone de livraison (ex : Sousse)
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Zone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom;
}