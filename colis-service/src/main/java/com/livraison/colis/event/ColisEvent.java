package com.livraison.colis.event;

import lombok.*;

// Message envoyé à RabbitMQ quand un colis est créé ou change de statut
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ColisEvent {
    private String codeSuivi;
    private String description;
    private String statut;
    private String nomExpediteur;
    private String emailExpediteur;
    private String nomLivreur;
    private String zone;
}
