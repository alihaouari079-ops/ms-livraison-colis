package com.livraison.livreur.service;

import com.livraison.livreur.dto.LivreurDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IServiceLivreur {
    Page<LivreurDTO> getAllLivreurs(int page, int size);
    LivreurDTO getLivreurById(Long id);
    List<LivreurDTO> getLivreursByZone(String nomZone);
    LivreurDTO addLivreur(LivreurDTO dto);
    LivreurDTO addZoneToLivreur(Long livreurId, String nomZone);
}