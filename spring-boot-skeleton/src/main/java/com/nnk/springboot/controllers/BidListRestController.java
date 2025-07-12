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

import com.nnk.springboot.domain.BidList;
import com.nnk.springboot.services.BidListService;

import jakarta.validation.Valid;

/**
 * Contrôleur REST permettant de gérer les entités BidList.
 *
 * Ce contrôleur expose des endpoints pour effectuer des opérations
 * CRUD (Créer, Lire, Mettre à jour, Supprimer) via des requêtes HTTP.
 *
 * URL de base : http://localhost:8080/api/bidList
 */
@RestController
@RequestMapping("/api/bidList")
public class BidListRestController {

    @Autowired
    private BidListService bidListService;

    /**
     * Récupère la liste complète des BidList enregistrés en base.
     *
     * URL : GET http://localhost:8080/api/bidList
     *
     * @return une liste d'objets BidList.
     */
    @GetMapping
    public List<BidList> getAllBidLists() {
        return bidListService.findAll();
    }

    /**
     * Récupère un BidList spécifique à partir de son ID.
     *
     * URL : GET http://localhost:8080/api/bidList/{id}
     *
     * @param id l'identifiant du BidList à récupérer.
     * @return l'objet BidList s'il existe, sinon 404 Not Found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<BidList> getBidListById(@PathVariable Integer id) {
        return bidListService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crée un nouveau BidList.
     *
     * URL : POST http://localhost:8080/api/bidList
     *
     * Exemple JSON à envoyer (body > raw > JSON) :
     * {
     *   "account": "CompteTest",
     *   "type": "TypeA",
     *   "bidQuantity": 150.5
     * }
     *
     * @param bidList l'objet BidList à créer (validé automatiquement).
     * @return l'objet BidList créé.
     */
    @PostMapping
    public ResponseEntity<BidList> createBidList(@Valid @RequestBody BidList bidList) {
        BidList savedBid = bidListService.save(bidList);
        return ResponseEntity.ok(savedBid);
    }

    /**
     * Met à jour un BidList existant à partir de son ID.
     *
     * URL : PUT http://localhost:8080/api/bidList/{id}
     *
     * Exemple JSON à envoyer :
     * {
     *   "account": "CompteModifié",
     *   "type": "TypeB",
     *   "bidQuantity": 200.0
     * }
     *
     * @param id l'identifiant du BidList à mettre à jour.
     * @param bidList les nouvelles données du BidList.
     * @return l'objet BidList mis à jour, ou 404 Not Found si l’ID n’existe pas.
     */
    @PutMapping("/{id}")
    public ResponseEntity<BidList> updateBidList(@PathVariable Integer id, @Valid @RequestBody BidList bidList) {
        if (!bidListService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        bidList.setBidListId(id);
        BidList updatedBid = bidListService.save(bidList);
        return ResponseEntity.ok(updatedBid);
    }

    /**
     * Supprime un BidList à partir de son ID.
     *
     * URL : DELETE http://localhost:8080/api/bidList/{id}
     *
     * @param id l'identifiant du BidList à supprimer.
     * @return 200 OK si la suppression est réussie, sinon 404 Not Found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBidList(@PathVariable Integer id) {
        if (!bidListService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        bidListService.delete(id);
        return ResponseEntity.ok().build();
    }
}