package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.entities.Contrat;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ContratRepository extends JpaRepository<Contrat, Long> {

    // Scénario 14 : Rechercher les contrats dont la date de début est postérieure à une date donnée
    List<Contrat> findByDateDebutAfter(LocalDate date);

    // Scénario 15 : Rechercher les contrats dont la date de fin est antérieure à une date donnée
    List<Contrat> findByDateFinBefore(LocalDate date);
}
