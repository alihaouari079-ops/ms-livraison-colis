package com.livraison.colis.clients;

import com.livraison.colis.model.Expediteur;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Appel synchrone vers expediteur-service (adresse trouvée grâce à Eureka)
@FeignClient(name = "expediteur-service")
public interface ExpediteurRestClient {

    @GetMapping("/api/expediteurs/{id}")
    Expediteur getExpediteurById(@PathVariable("id") Long id);
}