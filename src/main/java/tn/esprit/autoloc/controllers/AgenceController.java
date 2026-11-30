package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.services.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@AllArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    // CRUD de base
    @PostMapping
    public ResponseEntity<Agence> addAgence(@RequestBody Agence agence) {
        return new ResponseEntity<>(agenceService.addAgence(agence), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Agence>> getAllAgences() {
        return ResponseEntity.ok(agenceService.getAllAgences());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Agence> getAgenceById(@PathVariable Long id) {
        return agenceService.getAgenceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Agence> updateAgence(@PathVariable Long id, @RequestBody Agence agence) {
        agence.setIdAgence(id);
        return ResponseEntity.ok(agenceService.updateAgence(agence));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgence(@PathVariable Long id) {
        agenceService.deleteAgence(id);
        return ResponseEntity.noContent().build();
    }

    // Scénario 4 : GET /api/agences/ville/{ville}
    @GetMapping("/ville/{ville}")
    public ResponseEntity<List<Agence>> findByVille(@PathVariable String ville) {
        return ResponseEntity.ok(agenceService.findByVille(ville));
    }

    // Scénario 7 : GET /api/agences/nom-termine/{suffix}
    @GetMapping("/nom-termine/{suffix}")
    public ResponseEntity<List<Agence>> findByNomEndingWith(@PathVariable String suffix) {
        return ResponseEntity.ok(agenceService.findByNomEndingWith(suffix));
    }
}
