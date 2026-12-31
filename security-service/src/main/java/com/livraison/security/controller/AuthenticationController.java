package com.livraison.security.controller;

import com.livraison.security.dto.LoginRequest;
import com.livraison.security.dto.SignUpRequest;
import com.livraison.security.dto.UserDTO;
import com.livraison.security.service.IServiceAuthentication;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final IServiceAuthentication serviceAuthentication;

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> signUp(@Valid @RequestBody SignUpRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceAuthentication.signUp(request));
    }

    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody LoginRequest request) {
        return Map.of("access-token", serviceAuthentication.login(request));
    }

    // Affiche l'utilisateur connecté et ses autorités
    @GetMapping("/profile")
    public Map<String, Object> profile(Authentication authentication) {
        return Map.of(
                "username", authentication.getName(),
                "authorities", authentication.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority).toList());
    }

    // Seul un administrateur peut donner un rôle
    @PostMapping("/users/{username}/roles/{role}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_ADMIN')")
    public UserDTO ajouterRole(@PathVariable String username, @PathVariable String role) {
        return serviceAuthentication.ajouterRole(username, role);
    }
}
