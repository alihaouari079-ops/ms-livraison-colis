package com.livraison.security.config;

import com.livraison.security.dto.SignUpRequest;
import com.livraison.security.repository.AppUserRepository;
import com.livraison.security.service.IServiceAuthentication;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// Crée le premier compte administrateur si la base est vide
@Component
public class CreationAdmin implements CommandLineRunner {

    private final AppUserRepository userRepository;
    private final IServiceAuthentication serviceAuthentication;
    private final String motDePasse;

    public CreationAdmin(AppUserRepository userRepository,
                         IServiceAuthentication serviceAuthentication,
                         @Value("${admin.password}") String motDePasse) {
        this.userRepository = userRepository;
        this.serviceAuthentication = serviceAuthentication;
        this.motDePasse = motDePasse;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByUsername("admin")) {
            serviceAuthentication.signUp(new SignUpRequest("admin", "admin@example.com", motDePasse));
            serviceAuthentication.ajouterRole("admin", "ADMIN");
        }
    }
}
