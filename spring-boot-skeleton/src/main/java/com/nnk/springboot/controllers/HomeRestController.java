package com.nnk.springboot.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur REST pour la page d'accueil et la redirection admin.
 *
 * Ce contrôleur fournit des endpoints basiques accessibles via HTTP.
 * Il remplace les vues Thymeleaf par des réponses REST textuelles.
 *
 * URL de base : http://localhost:8080/api/home
 */
@RestController
@RequestMapping("/api/home")
public class HomeRestController {

    /**
     * Endpoint REST pour accéder à la page d'accueil.
     *
     * URL : GET http://localhost:8080/api/home
     *
     * @return Message d'accueil.
     */
    @GetMapping
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("Bienvenue sur l'accueil de l'application.");
    }

    /**
     * Endpoint REST simulant l'accès à la page d'accueil admin.
     *
     * URL : GET http://localhost:8080/api/home/admin
     *
     * @return Message indiquant une redirection vers la liste des bids.
     */
    @GetMapping("/admin")
    public ResponseEntity<String> adminHome() {
        return ResponseEntity.ok("Redirection vers /bidList/list (accès admin).");
    }
}
