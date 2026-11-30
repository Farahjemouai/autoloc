package tn.esprit.autoloc.services.impl;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.repositories.AgenceRepository;
import tn.esprit.autoloc.services.IAgenceService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final AgenceRepository agenceRepository;

    @Override
    public Agence addAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence updateAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public void deleteAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public Optional<Agence> getAgenceById(Long id) {
        return agenceRepository.findById(id);
    }

    @Override
    public List<Agence> getAllAgences() {
        return agenceRepository.findAll();
    }

    // Scénario 4
    @Override
    public List<Agence> findByVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    // Scénario 7
    @Override
    public List<Agence> findByNomEndingWith(String nom) {
        return agenceRepository.findByNomEndingWith(nom);
    }

    // Scheduling Q2
    @Scheduled(fixedDelay = 120000)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();
        System.out.println("=== Suivi des agences ===");
        System.out.println("Nombre total d'agences : " + agences.size());
        System.out.println("Date et heure : " + LocalDateTime.now());
        System.out.println("========================");
    }
}
