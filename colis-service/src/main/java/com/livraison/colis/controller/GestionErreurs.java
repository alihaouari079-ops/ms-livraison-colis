package com.livraison.colis.controller;

import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Transforme les erreurs métier en réponses HTTP claires
@RestControllerAdvice
public class GestionErreurs {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> introuvable(EntityNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> conflit(IllegalStateException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }

    // Un autre microservice ne répond pas
    @ExceptionHandler(FeignException.class)
    public ResponseEntity<String> serviceIndisponible(FeignException e) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body("Un service nécessaire ne répond pas, réessayez plus tard");
    }
}