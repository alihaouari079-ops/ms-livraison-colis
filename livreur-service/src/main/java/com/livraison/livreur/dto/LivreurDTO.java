package com.livraison.livreur.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

// Données échangées avec le client : les zones sont de simples noms
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class LivreurDTO {

    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @NotBlank(message = "Le téléphone est obligatoire")
    private String telephone;

    // Facultatif : sans valeur, le livreur est disponible
    private Boolean disponible;

    private List<String> zones = new ArrayList<>();
}
