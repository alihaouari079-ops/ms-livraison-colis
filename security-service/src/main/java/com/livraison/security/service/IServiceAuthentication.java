package com.livraison.security.service;

import com.livraison.security.dto.LoginRequest;
import com.livraison.security.dto.SignUpRequest;
import com.livraison.security.dto.UserDTO;

public interface IServiceAuthentication {
    UserDTO signUp(SignUpRequest request);
    String login(LoginRequest request);
    UserDTO ajouterRole(String username, String role);
}
