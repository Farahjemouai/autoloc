package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Voiture;
import tn.esprit.autoloc.entities.enums.Categorie;
import tn.esprit.autoloc.entities.enums.EtatVoiture;
import tn.esprit.autoloc.services.IVoitureService;

import java.util.List;

@RestController
@RequestMapping("/api/voitures")
@AllArgsConstructor
public class VoitureController {

    private final IVoitureService voitureService;

    // CRUD de base
    @PostMapping
    public ResponseEntity<Voiture> addVoiture(@RequestBody Voiture voiture) {
        return new ResponseEntity<>(voitureService.addVoiture(voiture), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Voiture>> getAllVoitures() {
        return ResponseEntity.ok(voitureService.getAllVoitures());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Voiture> getVoitureById(@PathVariable Long id) {
        return voitureService.getVoitureById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Voiture> updateVoiture(@PathVariable Long id, @RequestBody Voiture voiture) {
        voiture.setIdVoiture(id);
        return ResponseEntity.ok(voitureService.updateVoiture(voiture));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVoiture(@PathVariable Long id) {
        voitureService.deleteVoiture(id);
        return ResponseEntity.noContent().build();
    }

    // Scénario 1 : GET /api/voitures/marque/{marque}
    @GetMapping("/marque/{marque}")
    public ResponseEntity<List<Voiture>> findByMarque(@PathVariable String marque) {
        return ResponseEntity.ok(voitureService.findByMarque(marque));
    }

    // Scénario 2 : GET /api/voitures/categorie/{categorie}
    @GetMapping("/categorie/{categorie}")
    public ResponseEntity<List<Voiture>> findByCategorie(@PathVariable Categorie categorie) {
        return ResponseEntity.ok(voitureService.findByCategorie(categorie));
    }

    // Scénario 3 : GET /api/voitures/etat/{etat}
    @GetMapping("/etat/{etat}")
    public ResponseEntity<List<Voiture>> findByEtat(@PathVariable EtatVoiture etat) {
        return ResponseEntity.ok(voitureService.findByEtat(etat));
    }

    // Scénario 5 : GET /api/voitures/marque-contient/{marque}
    @GetMapping("/marque-contient/{marque}")
    public ResponseEntity<List<Voiture>> findByMarqueContaining(@PathVariable String marque) {
        return ResponseEntity.ok(voitureService.findByMarqueContaining(marque));
    }

    // Scénario 6 : GET /api/voitures/modele-commence/{modele}
    @GetMapping("/modele-commence/{modele}")
    public ResponseEntity<List<Voiture>> findByModeleStartingWith(@PathVariable String modele) {
        return ResponseEntity.ok(voitureService.findByModeleStartingWith(modele));
    }

    // Scénario 8 : GET /api/voitures/prix-superieur/{prix}
    @GetMapping("/prix-superieur/{prix}")
    public ResponseEntity<List<Voiture>> findByPrixParJourGreaterThan(@PathVariable double prix) {
        return ResponseEntity.ok(voitureService.findByPrixParJourGreaterThan(prix));
    }

    // Scénario 9 : GET /api/voitures/prix-inferieur/{prix}
    @GetMapping("/prix-inferieur/{prix}")
    public ResponseEntity<List<Voiture>> findByPrixParJourLessThan(@PathVariable double prix) {
        return ResponseEntity.ok(voitureService.findByPrixParJourLessThan(prix));
    }

    // Scénario 10 : GET /api/voitures/prix-superieur-egal/{prix}
    @GetMapping("/prix-superieur-egal/{prix}")
    public ResponseEntity<List<Voiture>> findByPrixParJourGreaterThanEqual(@PathVariable double prix) {
        return ResponseEntity.ok(voitureService.findByPrixParJourGreaterThanEqual(prix));
    }

    // Scénario 11 : GET /api/voitures/marque/{marque}/etat/{etat}
    @GetMapping("/marque/{marque}/etat/{etat}")
    public ResponseEntity<List<Voiture>> findByMarqueAndEtat(@PathVariable String marque, @PathVariable EtatVoiture etat) {
        return ResponseEntity.ok(voitureService.findByMarqueAndEtat(marque, etat));
    }

    // Scénario 12 : GET /api/voitures/categories?cats=SUV&cats=BERLINE
    @GetMapping("/categories")
    public ResponseEntity<List<Voiture>> findByCategorieIn(@RequestParam List<Categorie> cats) {
        return ResponseEntity.ok(voitureService.findByCategorieIn(cats));
    }

    // Scénario 13 : GET /api/voitures/marque/{marque}/prix-max/{prix}
    @GetMapping("/marque/{marque}/prix-max/{prix}")
    public ResponseEntity<List<Voiture>> findByMarqueAndPrixParJourLessThan(@PathVariable String marque, @PathVariable double prix) {
        return ResponseEntity.ok(voitureService.findByMarqueAndPrixParJourLessThan(marque, prix));
    }

    // Scénario 17 : GET /api/voitures/disponibles-par-prix-asc
    @GetMapping("/disponibles-par-prix-asc")
    public ResponseEntity<List<Voiture>> findDisponiblesParPrixAsc() {
        return ResponseEntity.ok(voitureService.findByEtatOrderByPrixParJourAsc(EtatVoiture.DISPONIBLE));
    }

    // Scénario 18 : GET /api/voitures/par-prix-desc
    @GetMapping("/par-prix-desc")
    public ResponseEntity<List<Voiture>> findAllParPrixDesc() {
        return ResponseEntity.ok(voitureService.findAllByOrderByPrixParJourDesc());
    }
}
