package boldair.dao;

import boldair.data.Benevole;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;

import java.util.List;

public interface DaoBenevole extends CrudRepository<Benevole, Long> {

    // Récupérer tous les bénévoles (sans pagination)
    @NonNull
    List<Benevole> findAll();

    // Récupérer tous les bénévoles avec pagination
    Page<Benevole> findAll(Pageable pageable);

    // Rechercher un bénévole par nom exact
    Benevole findByNom(String nom);

    // Rechercher par nom ou email (recherche floue, insensible à la casse)
    Page<Benevole> findByNomContainingIgnoreCaseOrEmailContainingIgnoreCase(
        String nom, String email, Pageable pageable
    );

    // Vérification d’unicité du nom (utile pour formulaire d'édition)
    @Query("SELECT COUNT(*) FROM benevole WHERE nom = :nom AND id = :id")
    int countByNomAndNotId(String nom, String matricule);

    // Variante avec les méthodes conventionnelles Spring Data
    int countByNomAndMatriculeNot(String nom, String matricule);

	Page<Benevole> findByNomContainingIgnoreCaseOrEmailContainingIgnoreCase( String search, String search2,
			PageRequest pageable );
}
