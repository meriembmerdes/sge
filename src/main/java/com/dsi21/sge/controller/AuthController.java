package com.dsi21.sge.controller;

import com.dsi21.sge.dto.AuthResponse;
import com.dsi21.sge.dto.LoginRequest;
import com.dsi21.sge.model.Role;
import com.dsi21.sge.model.Utilisateur;
import com.dsi21.sge.repository.UtilisateurRepository;
import com.dsi21.sge.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UtilisateurRepository utilisateurRepo;
    @Autowired private JwtService jwtService;
    @Autowired private AuthenticationManager authManager;
    @Autowired private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody LoginRequest req) {
        if (utilisateurRepo.findByUsername(
                req.getUsername()).isPresent())
            return ResponseEntity.badRequest()
                    .body("Username deja utilise");
        Utilisateur u = new Utilisateur();
        u.setUsername(req.getUsername());
        u.setPassword(
                passwordEncoder.encode(req.getPassword()));
        u.setRole(req.getRole());
        utilisateurRepo.save(u);
        return ResponseEntity.status(201).body(
                new AuthResponse(
                        jwtService.generateToken(u),
                        u.getRole().name()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest req) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getUsername(), req.getPassword()));
        Utilisateur u = utilisateurRepo
                .findByUsername(req.getUsername()).orElseThrow();
        return ResponseEntity.ok(
                new AuthResponse(
                        jwtService.generateToken(u),
                        u.getRole().name()));
    }

}
