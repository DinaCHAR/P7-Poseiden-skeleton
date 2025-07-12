package com.nnk.springboot.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nnk.springboot.domain.User;
import com.nnk.springboot.repositories.UserRepository;

import jakarta.validation.Valid;

/**
 * Contrôleur REST pour gérer les utilisateurs (User).
 *
 * Fournit des endpoints pour effectuer des opérations CRUD sur les utilisateurs,
 * avec encodage des mots de passe via BCrypt.
 *
 * URL de base : http://localhost:8080/api/user
 */
@RestController
@RequestMapping("/api/user")
public class UserRestController {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    /**
     * Récupère tous les utilisateurs.
     *
     * URL : GET http://localhost:8080/api/user
     *
     * @return Liste de tous les utilisateurs en base.
     */
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Récupère un utilisateur par son ID.
     *
     * URL : GET http://localhost:8080/api/user/{id}
     *
     * @param id ID de l'utilisateur recherché.
     * @return Utilisateur correspondant ou 404 si introuvable.
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Integer id) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setPassword(""); // Ne pas exposer le mot de passe
                    return ResponseEntity.ok(user);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crée un nouvel utilisateur avec encodage du mot de passe.
     *
     * URL : POST http://localhost:8080/api/user
     *
     * Exemple JSON à envoyer :
     * {
     *   "username": "admin",
     *   "password": "P@ssword1",
     *   "fullname": "Admin User",
     *   "role": "ADMIN"
     * }
     *
     * @param user L'utilisateur à créer.
     * @return L'utilisateur enregistré.
     */
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        User saved = userRepository.save(user);
        return ResponseEntity.ok(saved);
    }

    /**
     * Met à jour un utilisateur existant (avec encodage du mot de passe).
     *
     * URL : PUT http://localhost:8080/api/user/{id}
     *
     * Exemple JSON :
     * {
     *   "username": "newuser",
     *   "password": "NewP@ssword1",
     *   "fullname": "Nouvel Utilisateur",
     *   "role": "USER"
     * }
     *
     * @param id ID de l'utilisateur à modifier.
     * @param user Données à mettre à jour.
     * @return L'utilisateur mis à jour ou 404 si non trouvé.
     */
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Integer id, @Valid @RequestBody User user) {
        return userRepository.findById(id)
                .map(existingUser -> {
                    user.setId(id);
                    user.setPassword(encoder.encode(user.getPassword()));
                    User updated = userRepository.save(user);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Supprime un utilisateur par son ID.
     *
     * URL : DELETE http://localhost:8080/api/user/{id}
     *
     * @param id ID de l'utilisateur à supprimer.
     * @return 200 OK si supprimé, sinon 404 Not Found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteUser(@PathVariable Integer id) {
        return userRepository.findById(id)
                .map(user -> {
                    userRepository.delete(user);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
