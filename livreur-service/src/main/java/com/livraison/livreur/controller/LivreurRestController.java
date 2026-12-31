package com.livraison.livreur.controller;

import com.livraison.livreur.dto.LivreurDTO;
import com.livraison.livreur.service.IServiceLivreur;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livreurs")
@RequiredArgsConstructor
public class LivreurRestController {

    private final IServiceLivreur serviceLivreur;

    @GetMapping
    public Page<LivreurDTO> getAll(@RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "5") int size) {
        return serviceLivreur.getAllLivreurs(page, size);
    }

    @GetMapping("/{id}")
    public LivreurDTO getById(@PathVariable Long id) {
        return serviceLivreur.getLivreurById(id);
    }

    @GetMapping("/zone/{nomZone}")
    public List<LivreurDTO> getByZone(@PathVariable String nomZone) {
        return serviceLivreur.getLivreursByZone(nomZone);
    }

    @PostMapping
    public ResponseEntity<LivreurDTO> add(@Valid @RequestBody LivreurDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceLivreur.addLivreur(dto));
    }

    @PostMapping("/{id}/zones/{nomZone}")
    public LivreurDTO addZone(@PathVariable Long id, @PathVariable String nomZone) {
        return serviceLivreur.addZoneToLivreur(id, nomZone);
    }
}