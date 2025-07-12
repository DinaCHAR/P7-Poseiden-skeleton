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

import com.nnk.springboot.domain.RuleName;
import com.nnk.springboot.services.RuleNameService;

import jakarta.validation.Valid;

/**
 * Contrôleur REST pour gérer les entités RuleName.
 *
 * Permet les opérations CRUD (Créer, Lire, Modifier, Supprimer)
 * sur les règles via des appels HTTP, testables avec Postman.
 *
 * URL de base : http://localhost:8080/api/ruleName
 */
@RestController
@RequestMapping("/api/ruleName")
public class RuleNameRestController {

    @Autowired
    private RuleNameService ruleNameService;

    /**
     * Récupère la liste de toutes les règles (RuleName).
     *
     * URL : GET http://localhost:8080/api/ruleName
     *
     * @return Liste de tous les RuleName.
     */
    @GetMapping
    public List<RuleName> getAllRuleNames() {
        return ruleNameService.findAll();
    }

    /**
     * Récupère une règle spécifique par son identifiant.
     *
     * URL : GET http://localhost:8080/api/ruleName/{id}
     *
     * @param id Identifiant de la règle à récupérer.
     * @return L'objet RuleName trouvé ou 404 s'il n'existe pas.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RuleName> getRuleNameById(@PathVariable Integer id) {
        return ruleNameService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crée une nouvelle règle.
     *
     * URL : POST http://localhost:8080/api/ruleName
     *
     * Exemple JSON à envoyer :
     * {
     *   "name": "Rule A",
     *   "description": "Description de la règle",
     *   "json": "{}",
     *   "template": "template A",
     *   "sqlStr": "SELECT * FROM table",
     *   "sqlPart": "WHERE id = 1"
     * }
     *
     * @param ruleName L’objet RuleName à créer (validé automatiquement).
     * @return L’objet RuleName créé.
     */
    @PostMapping
    public ResponseEntity<RuleName> createRuleName(@Valid @RequestBody RuleName ruleName) {
        RuleName saved = ruleNameService.save(ruleName);
        return ResponseEntity.ok(saved);
    }

    /**
     * Met à jour une règle existante par son identifiant.
     *
     * URL : PUT http://localhost:8080/api/ruleName/{id}
     *
     * Exemple JSON :
     * {
     *   "name": "Rule B",
     *   "description": "Nouvelle description",
     *   "json": "{\"key\": \"value\"}",
     *   "template": "template B",
     *   "sqlStr": "SELECT * FROM new_table",
     *   "sqlPart": "WHERE active = true"
     * }
     *
     * @param id L'identifiant de la règle à modifier.
     * @param ruleName Les nouvelles données de la règle.
     * @return L'objet RuleName mis à jour ou 404 Not Found si l'ID n'existe pas.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RuleName> updateRuleName(@PathVariable Integer id, @Valid @RequestBody RuleName ruleName) {
        if (!ruleNameService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        ruleName.setId(id);
        RuleName updated = ruleNameService.save(ruleName);
        return ResponseEntity.ok(updated);
    }

    /**
     * Supprime une règle par son identifiant.
     *
     * URL : DELETE http://localhost:8080/api/ruleName/{id}
     *
     * @param id L'identifiant de la règle à supprimer.
     * @return 200 OK si supprimée, 404 si non trouvée.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRuleName(@PathVariable Integer id) {
        if (!ruleNameService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        ruleNameService.delete(id);
        return ResponseEntity.ok().build();
    }
}