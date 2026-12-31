package com.livraison.security.service;

import com.livraison.security.dto.LoginRequest;
import com.livraison.security.dto.SignUpRequest;
import com.livraison.security.dto.UserDTO;
import com.livraison.security.entities.AppRole;
import com.livraison.security.entities.AppUser;
import com.livraison.security.repository.AppRoleRepository;
import com.livraison.security.repository.AppUserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceAuthentication implements IServiceAuthentication {

    private static final long DUREE_TOKEN_MINUTES = 60;

    private final AppUserRepository userRepository;
    private final AppRoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;

    // Sign up : crée un compte avec le rôle USER
    @Override
    @Transactional
    public UserDTO signUp(SignUpRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalStateException("Ce nom d'utilisateur existe déjà");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalStateException("Cet email est déjà utilisé");
        }
        AppUser user = new AppUser();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.getRoles().add(chercherRole("USER"));
        return toDTO(userRepository.save(user));
    }

    // Sign in : vérifie le mot de passe puis fabrique le JWT
    @Override
    public String login(LoginRequest request) {
        // Lance une AuthenticationException si le mot de passe est faux
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));

        String roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(a -> a.startsWith("ROLE_"))
                .collect(Collectors.joining(" "));

        Instant maintenant = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuedAt(maintenant)
                .expiresAt(maintenant.plus(DUREE_TOKEN_MINUTES, ChronoUnit.MINUTES))
                .subject(authentication.getName())
                .claim("scope", roles)
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS512).build();
        return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }

    @Override
    @Transactional
    public UserDTO ajouterRole(String username, String role) {
        AppUser user = userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable : " + username));
        AppRole appRole = chercherRole(role);
        if (user.getRoles().contains(appRole)) {
            throw new IllegalStateException("L'utilisateur a déjà ce rôle");
        }
        user.getRoles().add(appRole);
        return toDTO(user);
    }

    private AppRole chercherRole(String role) {
        return roleRepository.findByRole(role)
                .orElseThrow(() -> new EntityNotFoundException("Rôle introuvable : " + role));
    }

    private UserDTO toDTO(AppUser user) {
        return new UserDTO(user.getId(), user.getUsername(), user.getEmail(),
                user.getRoles().stream().map(AppRole::getRole).toList());
    }
}
