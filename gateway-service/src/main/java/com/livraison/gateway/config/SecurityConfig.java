package com.livraison.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.web.server.SecurityWebFilterChain;

import javax.crypto.spec.SecretKeySpec;

// La gateway vérifie le JWT et le rôle avant d'envoyer la requête à un microservice
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    private static final String ADMIN = "SCOPE_ROLE_ADMIN";

    @Value("${jwt-secret}")
    private String secretKey;

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeExchange(ex -> ex
                        // Public : créer un compte, se connecter, suivre un colis avec son code
                        .pathMatchers(HttpMethod.POST, "/security-service/auth/signup",
                                "/security-service/auth/login").permitAll()
                        .pathMatchers(HttpMethod.GET, "/colis-service/api/colis/suivi/**").permitAll()
                        // Réservé à l'administrateur
                        .pathMatchers(HttpMethod.POST, "/livreur-service/**",
                                "/expediteur-service/**").hasAuthority(ADMIN)
                        .pathMatchers(HttpMethod.PUT, "/colis-service/**").hasAuthority(ADMIN)
                        // Le reste : il faut être connecté
                        .anyExchange().authenticated())
                .oauth2ResourceServer(oa -> oa.jwt(Customizer.withDefaults()))
                .build();
    }

    // Vérifie la signature du JWT avec la même clé que security-service
    @Bean
    public ReactiveJwtDecoder jwtDecoder() {
        SecretKeySpec cle = new SecretKeySpec(secretKey.getBytes(), "HmacSHA512");
        return NimbusReactiveJwtDecoder.withSecretKey(cle).macAlgorithm(MacAlgorithm.HS512).build();
    }
}
