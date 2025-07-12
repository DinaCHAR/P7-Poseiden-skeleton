package com.nnk.springboot.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nnk.springboot.domain.Rating;
import com.nnk.springboot.services.RatingService;

import jakarta.validation.Valid;

/**
 * Contrôleur REST pour gérer les entités Rating.
 *
 * Permet de faire les opérations CRUD via des requêtes HTTP (GET, POST, PUT, DELETE).
 * Ce contrôleur est destiné à être utilisé avec Postman ou un front JavaScript.
 *
 * URL de base : http://localhost:8080/api/rating
 */
@RestController
@RequestMapping("/api/rating")
public class RatingRestController {

    @Autowired
    private RatingService ratingService;

    /**
     * Récupère la liste de tous les ratings.
     *
     * URL : GET http://localhost:8080/api/rating
     *
     * @return Liste de tous les objets Rating.
     */
    @GetMapping
    public List<Rating> getAllRatings() {
        return ratingService.findAll();
    }

    /**
     * Récupère un rating spécifique par son ID.
     *
     * URL : GET http://localhost:8080/api/rating/{id}
     *
     * @param id Identifiant du rating recherché.
     * @return Le rating correspondant ou 404 s'il n'existe pas.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Rating> getRatingById(@PathVariable Integer id) {
        return ratingService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crée un nouveau rating.
     *
     * URL : POST http://localhost:8080/api/rating
     *
     * Exemple JSON à envoyer dans Postman :
     * {
     *   "moodysRating": "Aaa",
     *   "sandPRating": "AAA",
     *   "fitchRating": "AAA",
     *   "orderNumber": 1
     * }
     *
     * @param rating L'objet Rating à créer (valide).
     * @return L'objet Rating créé avec statut 200 OK.
     */
    @PostMapping
    public ResponseEntity<Rating> createRating(@Valid @RequestBody Rating rating) {
        Rating savedRating = ratingService.save(rating);
        return ResponseEntity.ok(savedRating);
    }

    /**
     * Met à jour un rating existant.
     *
     * URL : PUT http://localhost:8080/api/rating/{id}
     *
     * Exemple JSON :
     * {
     *   "moodysRating": "Baa2",
     *   "sandPRating": "BBB",
     *   "fitchRating": "BBB",
     *   "orderNumber": 2
     * }
     *
     * @param id L'ID du rating à modifier.
     * @param rating Les nouvelles données du rating.
     * @return L'objet Rating mis à jour ou 404 Not Found si l'ID n'existe pas.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Rating> updateRating(@PathVariable Integer id, @Valid @RequestBody Rating rating) {
        if (!ratingService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        rating.setId(id);
        Rating updatedRating = ratingService.save(rating);
        return ResponseEntity.ok(updatedRating);
    }

    /**
     * Supprime un rating par son ID.
     *
     * URL : DELETE http://localhost:8080/api/rating/{id}
     *
     * @param id Identifiant du rating à supprimer.
     * @return 200 OK si supprimé, 404 Not Found si non existant.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRating(@PathVariable Integer id) {
        if (!ratingService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        ratingService.delete(id);
        return ResponseEntity.ok().build();
    }
}