package boldair.dao;

import boldair.data.Participant;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DaoParticipant extends CrudRepository<Participant, Long> {

	// Récupérer tous les participants (sans pagination)
	@NonNull
	List<Participant> findAll();

	// Récupérer tous les participants avec pagination
	Page<Participant> findAll( Pageable pageable );

	// Rechercher un participant par matricule exact
	Participant findByMatricule( String matricule );

	// Rechercher par nom ou email (recherche floue, insensible à la casse)
	Page<Participant> findByNomContainingIgnoreCaseOrEmailContainingIgnoreCase(
			String nom, String email, Pageable pageable );

	// Vérification d’unicité du matricule (utile pour formulaire d'édition)
	@Query( "SELECT COUNT(*) FROM participant WHERE matricule = :matricule AND id <> COALESCE(:id, 0)" )
	int countByMatriculeAndNotId( @Param( "matricule" ) String matricule, @Param( "id" ) Long id );

	// Variante avec les méthodes conventionnelles Spring Data
	int countByNomAndIdNot( String nom, Long id );

	// Récupérer les participants avec limite et offset
	@Query( "SELECT * FROM participant LIMIT :limit OFFSET :offset" )
	List<Participant> findParticipantsWithLimitAndOffset( @Param( "limit" ) int limit, @Param( "offset" ) int offset );

	List<Participant> findByNomContainingIgnoreCase( String nom );

	@Query( "SELECT p FROM Participant p WHERE LOWER(p.nom) LIKE LOWER(CONCAT('%', :nom, '%'))" )
	List<Participant> rechercherParNom( @Param( "nom" ) String nom );
}
