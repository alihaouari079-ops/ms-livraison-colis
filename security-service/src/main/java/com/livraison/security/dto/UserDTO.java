package com.livraison.security.dto;

import java.util.List;

// Utilisateur renvoyé au client, sans le mot de passe
public record UserDTO(Long id, String username, String email, List<String> roles) {
}
