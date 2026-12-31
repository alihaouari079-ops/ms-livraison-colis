package com.livraison.notification.config;

import com.livraison.notification.event.ColisEvent;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.DefaultClassMapper;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class RabbitConfig {

    public static final String COLIS_EXCHANGE = "colis.exchange";
    public static final String COLIS_QUEUE = "colis.notification.queue";
    // * remplace un mot : accepte colis.cree et colis.statut
    public static final String ROUTING_KEY_COLIS = "colis.*";

    // L'échangeur : reçoit les messages de colis-service
    @Bean
    public TopicExchange colisExchange() {
        return new TopicExchange(COLIS_EXCHANGE);
    }

    // La file d'attente : garde les messages même si ce service est arrêté
    @Bean
    public Queue colisQueue() {
        return QueueBuilder.durable(COLIS_QUEUE).build();
    }

    // La liaison entre l'échangeur et la file
    @Bean
    public Binding colisBinding(Queue colisQueue, TopicExchange colisExchange) {
        return BindingBuilder.bind(colisQueue).to(colisExchange).with(ROUTING_KEY_COLIS);
    }

    // Convertit le JSON reçu en objet ColisEvent
    @Bean
    public MessageConverter jsonMessageConverter() {
        DefaultClassMapper classMapper = new DefaultClassMapper();
        classMapper.setTrustedPackages("com.livraison.colis.event");
        classMapper.setIdClassMapping(
                Map.of("com.livraison.colis.event.ColisEvent", ColisEvent.class));
        JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();
        converter.setClassMapper(classMapper);
        return converter;
    }
}
