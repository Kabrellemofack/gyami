package boldair.dao;

import boldair.data.Poste;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;

import java.util.List;

public interface DaoPoste extends CrudRepository<Poste, Long> {

    // Méthode pour trouver tous les postes
    @NonNull
    List<Poste> findAll();

    // Méthode pour trouver un poste par son nom
    Poste findByNom(String nom);

    // Méthode pour trouver un poste par son nom ou par horaire d'intervention avec pagination
    Page<Poste> findByNomContainingIgnoreCaseOrHoraireDinterventionContainingIgnoreCase(
            String nom, String horaireDintervention, Pageable pageable);

    // Exemple de méthode personnalisée pour trouver les postes par nombre de places
    @Query("SELECT * FROM poste WHERE nombre_de_places >= :nombreDePlaces")
    List<Poste> findPostesWithMinPlaces(int nombreDePlaces);

    // Méthode pour obtenir tous les postes avec pagination
    Page<Poste> findAll(Pageable pageable);
}
