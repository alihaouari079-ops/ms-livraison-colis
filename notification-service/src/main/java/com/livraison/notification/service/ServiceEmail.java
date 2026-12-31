package com.livraison.notification.service;

import com.livraison.notification.event.ColisEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class ServiceEmail {

    private final JavaMailSender mailSender;
    private final String adresseEnvoi;

    public ServiceEmail(JavaMailSender mailSender,
                        @Value("${notification.email.from}") String adresseEnvoi) {
        this.mailSender = mailSender;
        this.adresseEnvoi = adresseEnvoi;
    }

    // Prépare et envoie l'email à l'expéditeur du colis
    public void envoyer(ColisEvent event) {
        SimpleMailMessage email = new SimpleMailMessage();
        email.setFrom(adresseEnvoi);
        email.setTo(event.emailExpediteur());
        email.setSubject("Colis " + event.codeSuivi() + " : " + event.statut());
        email.setText("""
                Bonjour %s,

                %s

                Code de suivi : %s
                Contenu : %s
                Zone : %s
                Livreur : %s

                L'équipe Livraison
                """.formatted(event.nomExpediteur(), phrase(event.statut()), event.codeSuivi(),
                event.description(), event.zone(), event.nomLivreur()));
        mailSender.send(email);
    }

    private String phrase(String statut) {
        return switch (statut) {
            case "CREE" -> "Votre colis est enregistré.";
            case "EN_COURS" -> "Votre colis est en route.";
            case "LIVRE" -> "Votre colis est livré.";
            case "RETOURNE" -> "Votre colis vous est retourné.";
            default -> "Le statut de votre colis a changé.";
        };
    }
}
