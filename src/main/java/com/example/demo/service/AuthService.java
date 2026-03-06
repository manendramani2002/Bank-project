package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.UserRepository;
import com.example.demo.model.Login;
import com.example.demo.model.User;
import com.example.demo.utils.JwtUtils;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository repo;

    @Autowired
    private JwtUtils utils;

    public AuthService(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    public String login(Login login) {

        // 🔐 Step 1: Authenticate user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        login.getEmail(),
                        login.getPassword()
                )
        );

        // If credentials are wrong, Spring automatically throws exception
        // No need to check isAuthenticated()

        // 🔎 Step 2: Fetch user from DB
        Optional<User> optionalUser = repo.findByEmail(login.getEmail());

        if (optionalUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        User user = optionalUser.get();

        // 🎟 Step 3: Generate JWT
        return utils.generateToken(
                user.getEmail(),
                user.getRole(),
                user.getId()
        );
    }
}