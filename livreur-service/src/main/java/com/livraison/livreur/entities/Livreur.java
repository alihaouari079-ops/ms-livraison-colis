package com.livraison.livreur.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Livreur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false, unique = true)
    private String telephone;

    private boolean disponible = true;

    // Un livreur peut couvrir plusieurs zones
    @ManyToMany
    @JoinTable(name = "livreur_zones",
            joinColumns = @JoinColumn(name = "livreur_id"),
            inverseJoinColumns = @JoinColumn(name = "zone_id"))
    private List<Zone> zones = new ArrayList<>();
}