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

import com.nnk.springboot.domain.Trade;
import com.nnk.springboot.services.TradeService;

import jakarta.validation.Valid;

/**
 * Contrôleur REST pour la gestion des entités Trade.
 *
 * Permet de réaliser les opérations CRUD via des requêtes HTTP.
 * Utilisable dans Postman ou via une interface front-end.
 *
 * URL de base : http://localhost:8080/api/trade
 */
@RestController
@RequestMapping("/api/trade")
public class TradeRestController {

    @Autowired
    private TradeService tradeService;

    /**
     * Récupère la liste de tous les trades enregistrés.
     *
     * URL : GET http://localhost:8080/api/trade
     *
     * @return Liste des objets Trade.
     */
    @GetMapping
    public List<Trade> getAllTrades() {
        return tradeService.findAll();
    }

    /**
     * Récupère un trade spécifique par son identifiant.
     *
     * URL : GET http://localhost:8080/api/trade/{id}
     *
     * @param id ID du trade à récupérer.
     * @return L’objet Trade correspondant ou 404 si non trouvé.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Trade> getTradeById(@PathVariable Integer id) {
        return tradeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crée un nouveau trade.
     *
     * URL : POST http://localhost:8080/api/trade
     *
     * Exemple JSON à envoyer :
     * {
     *   "account": "Compte X",
     *   "type": "Achat",
     *   "buyQuantity": 100.0
     * }
     *
     * @param trade Objet Trade à créer (valide).
     * @return L’objet Trade enregistré.
     */
    @PostMapping
    public ResponseEntity<Trade> createTrade(@Valid @RequestBody Trade trade) {
        Trade saved = tradeService.save(trade);
        return ResponseEntity.ok(saved);
    }

    /**
     * Met à jour un trade existant par son ID.
     *
     * URL : PUT http://localhost:8080/api/trade/{id}
     *
     * Exemple JSON :
     * {
     *   "account": "Compte Y",
     *   "type": "Vente",
     *   "buyQuantity": 200.0
     * }
     *
     * @param id ID du trade à mettre à jour.
     * @param trade Données à enregistrer.
     * @return L’objet Trade mis à jour ou 404 si non trouvé.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Trade> updateTrade(@PathVariable Integer id, @Valid @RequestBody Trade trade) {
        if (!tradeService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        trade.setTradeId(id);
        Trade updated = tradeService.save(trade);
        return ResponseEntity.ok(updated);
    }

    /**
     * Supprime un trade par son identifiant.
     *
     * URL : DELETE http://localhost:8080/api/trade/{id}
     *
     * @param id ID du trade à supprimer.
     * @return 200 OK si supprimé, sinon 404 Not Found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrade(@PathVariable Integer id) {
        if (!tradeService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        tradeService.delete(id);
        return ResponseEntity.ok().build();
    }
}