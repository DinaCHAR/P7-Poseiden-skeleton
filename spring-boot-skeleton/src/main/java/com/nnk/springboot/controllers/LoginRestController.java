package com.nnk.springboot.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nnk.springboot.repositories.UserRepository;

/**
 * Contrôleur REST pour les opérations liées à l'authentification
 * et à l'accès sécurisé des utilisateurs.
 *
 * URL de base : http://localhost:8080/api/app
 */
@RestController
@RequestMapping("/api/app")
public class LoginRestController {

    @Autowired
    private UserRepository userRepository;

    /**
     * Endpoint REST simulant la page de connexion.
     *
     * URL : GET http://localhost:8080/api/app/login
     *
     * @return Message indiquant que l'utilisateur doit se connecter.
     */
    @GetMapping("/login")
    public ResponseEntity<String> login() {
        return ResponseEntity.ok("Veuillez vous connecter à l'application.");
    }

    /**
     * Endpoint REST sécurisé qui retourne la liste des utilisateurs.
     *
     * URL : GET http://localhost:8080/api/app/secure/article-details
     *
     * @return Liste de tous les utilisateurs (au format JSON).
     */
    @GetMapping("/secure/article-details")
    public ResponseEntity<?> getAllUserArticles() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    /**
     * Endpoint REST affichant un message d'erreur d'autorisation.
     *
     * URL : GET http://localhost:8080/api/app/error
     *
     * @return Message d'erreur indiquant un accès non autorisé.
     */
    @GetMapping("/error")
    public ResponseEntity<String> error() {
        String errorMessage = "Vous n’êtes pas autorisé à accéder à cette ressource.";
        return ResponseEntity.status(403).body(errorMessage);
    }
}