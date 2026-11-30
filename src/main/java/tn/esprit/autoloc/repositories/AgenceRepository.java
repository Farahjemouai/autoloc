package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.entities.Agence;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Scénario 4 : Rechercher les agences situées dans une ville donnée
    List<Agence> findByVille(String ville);

    // Scénario 7 : Rechercher les agences dont le nom se termine par une chaîne
    List<Agence> findByNomEndingWith(String nom);
}
