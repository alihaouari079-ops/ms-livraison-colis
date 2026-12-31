package com.livraison.colis.service;

import com.livraison.colis.entities.Colis;
import com.livraison.colis.entities.StatutColis;

import java.util.List;

public interface IServiceColis {
    List<Colis> getAllColis();
    List<Colis> getColisByStatut(StatutColis statut);
    Colis getColisById(Long id);
    Colis suivreColis(String codeSuivi);
    Colis addColis(Colis colis);
    Colis changerStatut(Long id, StatutColis nouveauStatut);
}