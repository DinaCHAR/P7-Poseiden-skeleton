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

import com.nnk.springboot.domain.CurvePoint;
import com.nnk.springboot.services.CurveService;

import jakarta.validation.Valid;

/**
 * Contrôleur REST pour gérer les entités CurvePoint.
 *
 * Permet de réaliser des opérations CRUD via des appels HTTP
 * (GET, POST, PUT, DELETE), testables avec des outils comme Postman.
 *
 * URL de base : http://localhost:8080/api/curvePoint
 */
@RestController
@RequestMapping("/api/curvePoint")
public class CurvePointRestController {

    @Autowired
    private CurveService curveService;

    /**
     * Récupère la liste de tous les CurvePoint enregistrés en base.
     *
     * URL : GET http://localhost:8080/api/curvePoint
     *
     * @return Liste de tous les objets CurvePoint.
     */
    @GetMapping
    public List<CurvePoint> getAllCurvePoints() {
        return curveService.findAll();
    }

    /**
     * Récupère un CurvePoint spécifique par son identifiant.
     *
     * URL : GET http://localhost:8080/api/curvePoint/{id}
     *
     * @param id L'identifiant du CurvePoint à récupérer.
     * @return L'objet CurvePoint s'il est trouvé, sinon 404 Not Found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CurvePoint> getCurvePointById(@PathVariable Integer id) {
        return curveService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crée un nouveau CurvePoint.
     *
     * URL : POST http://localhost:8080/api/curvePoint
     *
     * Exemple JSON à envoyer dans Postman :
     * {
     *   "curveId": 10,
     *   "term": 2.5,
     *   "value": 100.0
     * }
     *
     * @param curvePoint Le CurvePoint à créer (valide).
     * @return L'objet CurvePoint créé.
     */
    @PostMapping
    public ResponseEntity<CurvePoint> createCurvePoint(@Valid @RequestBody CurvePoint curvePoint) {
        CurvePoint saved = curveService.save(curvePoint);
        return ResponseEntity.ok(saved);
    }

    /**
     * Met à jour un CurvePoint existant par son identifiant.
     *
     * URL : PUT http://localhost:8080/api/curvePoint/{id}
     *
     * Exemple JSON à envoyer :
     * {
     *   "curveId": 15,
     *   "term": 3.0,
     *   "value": 200.0
     * }
     *
     * @param id L'identifiant du CurvePoint à mettre à jour.
     * @param curvePoint Les nouvelles données à enregistrer.
     * @return L'objet CurvePoint mis à jour, ou 404 si non trouvé.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CurvePoint> updateCurvePoint(@PathVariable Integer id, @Valid @RequestBody CurvePoint curvePoint) {
        if (!curveService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        curvePoint.setId(id);
        CurvePoint updated = curveService.save(curvePoint);
        return ResponseEntity.ok(updated);
    }

    /**
     * Supprime un CurvePoint en base à partir de son ID.
     *
     * URL : DELETE http://localhost:8080/api/curvePoint/{id}
     *
     * @param id L'identifiant du CurvePoint à supprimer.
     * @return 200 OK si supprimé, ou 404 si l'identifiant est introuvable.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCurvePoint(@PathVariable Integer id) {
        if (!curveService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        curveService.delete(id);
        return ResponseEntity.ok().build();
    }
}