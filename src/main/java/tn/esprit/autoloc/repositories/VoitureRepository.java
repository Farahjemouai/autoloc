package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.entities.Voiture;
import tn.esprit.autoloc.entities.enums.Categorie;
import tn.esprit.autoloc.entities.enums.EtatVoiture;

import java.util.List;

@Repository
public interface VoitureRepository extends JpaRepository<Voiture, Long> {

    // Scénario 1 : Rechercher tous les véhicules ayant une marque précise
    List<Voiture> findByMarque(String marque);

    // Scénario 2 : Rechercher tous les véhicules d'une catégorie donnée
    List<Voiture> findByCategorie(Categorie categorie);

    // Scénario 3 : Rechercher les véhicules ayant le statut DISPONIBLE
    List<Voiture> findByEtat(EtatVoiture etat);

    // Scénario 5 : Rechercher les véhicules dont la marque contient une chaîne
    List<Voiture> findByMarqueContaining(String marque);

    // Scénario 6 : Rechercher les véhicules dont le modèle commence par une chaîne
    List<Voiture> findByModeleStartingWith(String modele);

    // Scénario 8 : Rechercher les véhicules dont le tarif est supérieur à 100 DT
    List<Voiture> findByPrixParJourGreaterThan(double prix);

    // Scénario 9 : Rechercher les véhicules dont le tarif est inférieur à 50 DT
    List<Voiture> findByPrixParJourLessThan(double prix);

    // Scénario 10 : Rechercher les véhicules dont le tarif est supérieur ou égal à 80 DT
    List<Voiture> findByPrixParJourGreaterThanEqual(double prix);

    // Scénario 11 : Rechercher les véhicules d'une marque ET ayant le statut DISPONIBLE
    List<Voiture> findByMarqueAndEtat(String marque, EtatVoiture etat);

    // Scénario 12 : Rechercher les véhicules de catégorie SUV OU BERLINE
    List<Voiture> findByCategorieIn(List<Categorie> categories);

    // Scénario 13 : Rechercher les véhicules d'une marque ET dont le tarif < 100 DT
    List<Voiture> findByMarqueAndPrixParJourLessThan(String marque, double prix);

    // Scénario 17 : Afficher les véhicules disponibles classés par tarif croissant
    List<Voiture> findByEtatOrderByPrixParJourAsc(EtatVoiture etat);

    // Scénario 18 : Afficher les véhicules classés par tarif décroissant
    List<Voiture> findAllByOrderByPrixParJourDesc();
}
