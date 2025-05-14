package boldair.dao;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;

import boldair.data.Benevole;

public interface DaoBenevole extends  CrudRepository<Benevole, Long> {

	   // Méthode pour trouver tous les postes
    @NonNull
	List<Benevole> findAll();

    // Méthode pour trouver un poste par son nom
   Benevole  findByNom(String nom);

   @Query("SELECT COUNT(*)=0 FROM benevole WHERE nom = :nom AND Matricule  <> COALESCE(:id, 0)")
	boolean verifierUnicitePseudo( String pseudo, Long id );
  

}
