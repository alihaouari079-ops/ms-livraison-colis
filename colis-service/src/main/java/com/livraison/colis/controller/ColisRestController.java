package com.livraison.colis.controller;

import com.livraison.colis.entities.Colis;
import com.livraison.colis.entities.StatutColis;
import com.livraison.colis.service.IServiceColis;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colis")
@RequiredArgsConstructor
public class ColisRestController {

    private final IServiceColis serviceColis;

    @Operation(summary = "Lister tous les colis")
    @GetMapping
    public List<Colis> getAll() {
        return serviceColis.getAllColis();
    }

    @Operation(summary = "Chercher un colis par son id")
    @GetMapping("/{id}")
    public Colis getById(@PathVariable Long id) {
        return serviceColis.getColisById(id);
    }

    @Operation(summary = "Lister les colis d'un statut")
    @GetMapping("/statut/{statut}")
    public List<Colis> getByStatut(@PathVariable StatutColis statut) {
        return serviceColis.getColisByStatut(statut);
    }

    @Operation(summary = "Suivre un colis avec son code")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Colis trouvé"),
            @ApiResponse(responseCode = "404", description = "Aucun colis avec ce code")
    })
    @GetMapping("/suivi/{codeSuivi}")
    public Colis suivre(@PathVariable String codeSuivi) {
        return serviceColis.suivreColis(codeSuivi);
    }

    @Operation(summary = "Ajouter un colis")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Colis créé"),
            @ApiResponse(responseCode = "404", description = "Expéditeur ou livreur introuvable"),
            @ApiResponse(responseCode = "409", description = "Livreur non disponible ou zone non couverte")
    })
    @PostMapping
    public ResponseEntity<Colis> add(@RequestBody Colis colis) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceColis.addColis(colis));
    }

    @Operation(summary = "Changer le statut d'un colis")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Statut changé"),
            @ApiResponse(responseCode = "409", description = "Changement interdit")
    })
    @PutMapping("/{id}/statut/{statut}")
    public Colis changerStatut(@PathVariable Long id, @PathVariable StatutColis statut) {
        return serviceColis.changerStatut(id, statut);
    }
}
