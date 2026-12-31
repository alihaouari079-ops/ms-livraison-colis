package com.livraison.colis.config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String COLIS_EXCHANGE = "colis.exchange";
    public static final String ROUTING_KEY_CREE = "colis.cree";
    public static final String ROUTING_KEY_STATUT = "colis.statut";

    @Bean
    public TopicExchange colisExchange() {
        return new TopicExchange(COLIS_EXCHANGE);
    }

    // Convertit l'objet ColisEvent en JSON avant l'envoi
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter("com.livraison.colis.event");
    }
}
