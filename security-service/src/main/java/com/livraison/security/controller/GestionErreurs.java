package com.livraison.security.controller;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Transforme les erreurs en réponses HTTP claires
@RestControllerAdvice
public class GestionErreurs {

    // Même message si le compte n'existe pas ou si le mot de passe est faux
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<String> loginIncorrect(BadCredentialsException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Nom d'utilisateur ou mot de passe incorrect");
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> introuvable(EntityNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> conflit(IllegalStateException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
}
