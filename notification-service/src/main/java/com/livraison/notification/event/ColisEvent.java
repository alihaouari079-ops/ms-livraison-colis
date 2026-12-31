package com.livraison.notification.event;

// Message reçu de colis-service (mêmes champs que dans colis-service)
public record ColisEvent(
        String codeSuivi,
        String description,
        String statut,
        String nomExpediteur,
        String emailExpediteur,
        String nomLivreur,
        String zone) {
}
