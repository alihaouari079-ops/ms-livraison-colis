package com.livraison.security.entities;

import jakarta.persistence.*;
import lombok.*;

// Rôle d'un utilisateur : ADMIN ou USER
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AppRole {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String role;
}
