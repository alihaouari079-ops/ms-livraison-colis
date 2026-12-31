package com.livraison.expediteur.service;

import com.livraison.expediteur.entities.Expediteur;

import java.util.List;

public interface IServiceExpediteur {
    List<Expediteur> getAllExpediteurs();
    Expediteur getExpediteurById(Long id);
    Expediteur addExpediteur(Expediteur expediteur);
}