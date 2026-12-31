package com.livraison.livreur.mapper;

import com.livraison.livreur.dto.LivreurDTO;
import com.livraison.livreur.entities.Livreur;
import com.livraison.livreur.entities.Zone;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LivreurMapper {

    // DTO -> entité : les zones sont ajoutées ensuite par le service
    public Livreur toEntity(LivreurDTO dto) {
        Livreur livreur = new Livreur();
        livreur.setNom(dto.getNom());
        livreur.setPrenom(dto.getPrenom());
        livreur.setTelephone(dto.getTelephone());
        livreur.setDisponible(dto.getDisponible() == null || dto.getDisponible());
        return livreur;
    }

    // Entité -> DTO : on garde seulement le nom des zones
    public LivreurDTO toDTO(Livreur livreur) {
        List<String> zones = livreur.getZones().stream().map(Zone::getNom).toList();
        return new LivreurDTO(livreur.getId(), livreur.getNom(), livreur.getPrenom(),
                livreur.getTelephone(), livreur.isDisponible(), zones);
    }

    public List<LivreurDTO> toDTOList(List<Livreur> livreurs) {
        return livreurs.stream().map(this::toDTO).toList();
    }
}
