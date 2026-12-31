package com.livraison.security.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Données envoyées pour créer un compte (le rôle n'est pas demandé : toujours USER)
public record SignUpRequest(
        @NotBlank String username,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 8, max = 72) String password) {
}
