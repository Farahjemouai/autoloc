package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Voiture;
import tn.esprit.autoloc.entities.enums.Categorie;
import tn.esprit.autoloc.entities.enums.EtatVoiture;

import java.util.List;
import java.util.Optional;

public interface IVoitureService {
    Voiture addVoiture(Voiture voiture);
    Voiture updateVoiture(Voiture voiture);
    void deleteVoiture(Long id);
    Optional<Voiture> getVoitureById(Long id);
    List<Voiture> getAllVoitures();

    // Scénario 1
    List<Voiture> findByMarque(String marque);
    // Scénario 2
    List<Voiture> findByCategorie(Categorie categorie);
    // Scénario 3
    List<Voiture> findByEtat(EtatVoiture etat);
    // Scénario 5
    List<Voiture> findByMarqueContaining(String marque);
    // Scénario 6
    List<Voiture> findByModeleStartingWith(String modele);
    // Scénario 8
    List<Voiture> findByPrixParJourGreaterThan(double prix);
    // Scénario 9
    List<Voiture> findByPrixParJourLessThan(double prix);
    // Scénario 10
    List<Voiture> findByPrixParJourGreaterThanEqual(double prix);
    // Scénario 11
    List<Voiture> findByMarqueAndEtat(String marque, EtatVoiture etat);
    // Scénario 12
    List<Voiture> findByCategorieIn(List<Categorie> categories);
    // Scénario 13
    List<Voiture> findByMarqueAndPrixParJourLessThan(String marque, double prix);
    // Scénario 17
    List<Voiture> findByEtatOrderByPrixParJourAsc(EtatVoiture etat);
    // Scénario 18
    List<Voiture> findAllByOrderByPrixParJourDesc();
}
