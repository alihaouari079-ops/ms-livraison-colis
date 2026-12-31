package com.livraison.notification.listener;

import com.livraison.notification.config.RabbitConfig;
import com.livraison.notification.event.ColisEvent;
import com.livraison.notification.service.ServiceEmail;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

// Le consommateur : appelé automatiquement à chaque message dans la file
@Component
public class ColisNotificationListener {

    private static final Logger log = LoggerFactory.getLogger(ColisNotificationListener.class);

    private final ServiceEmail serviceEmail;

    public ColisNotificationListener(ServiceEmail serviceEmail) {
        this.serviceEmail = serviceEmail;
    }

    @RabbitListener(queues = RabbitConfig.COLIS_QUEUE)
    public void recevoir(ColisEvent event) {
        log.info("Message reçu : {} -> {}", event.codeSuivi(), event.statut());
        serviceEmail.envoyer(event);
        log.info("Email envoyé à {}", event.emailExpediteur());
    }
}
