package com.livraison.expediteur.controller;

import com.livraison.expediteur.entities.Expediteur;
import com.livraison.expediteur.service.IServiceExpediteur;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expediteurs")
@RequiredArgsConstructor
public class ExpediteurRestController {

    private final IServiceExpediteur serviceExpediteur;

    @GetMapping
    public List<Expediteur> getAll() {
        return serviceExpediteur.getAllExpediteurs();
    }

    @GetMapping("/{id}")
    public Expediteur getById(@PathVariable Long id) {
        return serviceExpediteur.getExpediteurById(id);
    }

    @PostMapping
    public ResponseEntity<Expediteur> add(@RequestBody Expediteur expediteur) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceExpediteur.addExpediteur(expediteur));
    }
}