package com.livraison.colis.entities;

import com.livraison.colis.model.Expediteur;
import com.livraison.colis.model.Livreur;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Colis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Code donné au client pour suivre son colis (ex : COL-2026-0001)
    @Column(unique = true)
    private String codeSuivi;

    @Column(nullable = false)
    private String description;

    private double poids;

    @Column(nullable = false)
    private String adresse;

    @Column(nullable = false)
    private String zone;

    // Enregistré comme du texte dans la base (CREE, EN_COURS...)
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false)
    private StatutColis statut;

    @Column(nullable = false)
    private LocalDateTime dateCreation;

    // Références vers les autres microservices
    @Column(nullable = false)
    private Long expediteurId;

    @Column(nullable = false)
    private Long livreurId;

    // Détails reçus par OpenFeign : affichés au client, pas enregistrés dans la base
    @Transient
    private Expediteur expediteur;

    @Transient
    private Livreur livreur;
}