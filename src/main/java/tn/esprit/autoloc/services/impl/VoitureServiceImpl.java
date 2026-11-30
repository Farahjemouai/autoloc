package tn.esprit.autoloc.services.impl;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.entities.Voiture;
import tn.esprit.autoloc.entities.enums.Categorie;
import tn.esprit.autoloc.entities.enums.EtatVoiture;
import tn.esprit.autoloc.repositories.VoitureRepository;
import tn.esprit.autoloc.services.IVoitureService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class VoitureServiceImpl implements IVoitureService {

    private final VoitureRepository voitureRepository;

    @Override
    public Voiture addVoiture(Voiture voiture) {
        return voitureRepository.save(voiture);
    }

    @Override
    public Voiture updateVoiture(Voiture voiture) {
        return voitureRepository.save(voiture);
    }

    @Override
    public void deleteVoiture(Long id) {
        voitureRepository.deleteById(id);
    }

    @Override
    public Optional<Voiture> getVoitureById(Long id) {
        return voitureRepository.findById(id);
    }

    @Override
    public List<Voiture> getAllVoitures() {
        return voitureRepository.findAll();
    }

    // Scénario 1
    @Override
    public List<Voiture> findByMarque(String marque) {
        return voitureRepository.findByMarque(marque);
    }

    // Scénario 2
    @Override
    public List<Voiture> findByCategorie(Categorie categorie) {
        return voitureRepository.findByCategorie(categorie);
    }

    // Scénario 3
    @Override
    public List<Voiture> findByEtat(EtatVoiture etat) {
        return voitureRepository.findByEtat(etat);
    }

    // Scénario 5
    @Override
    public List<Voiture> findByMarqueContaining(String marque) {
        return voitureRepository.findByMarqueContaining(marque);
    }

    // Scénario 6
    @Override
    public List<Voiture> findByModeleStartingWith(String modele) {
        return voitureRepository.findByModeleStartingWith(modele);
    }

    // Scénario 8
    @Override
    public List<Voiture> findByPrixParJourGreaterThan(double prix) {
        return voitureRepository.findByPrixParJourGreaterThan(prix);
    }

    // Scénario 9
    @Override
    public List<Voiture> findByPrixParJourLessThan(double prix) {
        return voitureRepository.findByPrixParJourLessThan(prix);
    }

    // Scénario 10
    @Override
    public List<Voiture> findByPrixParJourGreaterThanEqual(double prix) {
        return voitureRepository.findByPrixParJourGreaterThanEqual(prix);
    }

    // Scénario 11
    @Override
    public List<Voiture> findByMarqueAndEtat(String marque, EtatVoiture etat) {
        return voitureRepository.findByMarqueAndEtat(marque, etat);
    }

    // Scénario 12
    @Override
    public List<Voiture> findByCategorieIn(List<Categorie> categories) {
        return voitureRepository.findByCategorieIn(categories);
    }

    // Scénario 13
    @Override
    public List<Voiture> findByMarqueAndPrixParJourLessThan(String marque, double prix) {
        return voitureRepository.findByMarqueAndPrixParJourLessThan(marque, prix);
    }

    // Scénario 17
    @Override
    public List<Voiture> findByEtatOrderByPrixParJourAsc(EtatVoiture etat) {
        return voitureRepository.findByEtatOrderByPrixParJourAsc(etat);
    }

    // Scénario 18
    @Override
    public List<Voiture> findAllByOrderByPrixParJourDesc() {
        return voitureRepository.findAllByOrderByPrixParJourDesc();
    }

    // Scheduling Q1
    @Scheduled(initialDelay = 5000, fixedRate = 60000)
    public void actualiserEtatVehicules() {
        List<Voiture> voitures = voitureRepository.findAll();
        System.out.println("=== Actualisation des véhicules ===");
        System.out.println("Nombre total de véhicules : " + voitures.size());
        System.out.println("Date et heure : " + LocalDateTime.now());
        System.out.println("===================================");
    }

    // Scheduling Q3
    @Scheduled(cron = "0 0 9 * * MON")
    public void genererRapportVehicules() {
        List<Voiture> voitures = voitureRepository.findAll();
        System.out.println("========== RAPPORT VÉHICULES ==========");
        System.out.println("Nombre total de véhicules : " + voitures.size());
        System.out.println("Date et heure de génération : " + LocalDateTime.now());
        System.out.println("========================================");
    }
}
