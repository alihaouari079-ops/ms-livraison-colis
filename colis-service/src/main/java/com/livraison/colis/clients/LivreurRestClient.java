package com.livraison.colis.clients;

import com.livraison.colis.model.Livreur;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Appel synchrone vers livreur-service (adresse trouvée grâce à Eureka)
@FeignClient(name = "livreur-service")
public interface LivreurRestClient {

    @GetMapping("/api/livreurs/{id}")
    Livreur getLivreurById(@PathVariable("id") Long id);
}