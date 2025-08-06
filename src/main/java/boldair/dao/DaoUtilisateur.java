package boldair.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import boldair.data.Utilisateur;

public interface DaoUtilisateur
		extends CrudRepository<Utilisateur, Long>, PagingAndSortingRepository<Utilisateur, Long> {

	Utilisateur findByEmail( String email );

	Page<Utilisateur> findAllByOrderByNom( Pageable pageable );

	Page<Utilisateur> findByNomContainingIgnoreCase( String nom, Pageable pageable );

	Page<Utilisateur> findByNomContainingIgnoreCaseOrEmailContainingIgnoreCaseOrderByNom( String nom,
			String email, Pageable pageable );

	@Query( "SELECT COUNT(*)=0 FROM utilisateur WHERE nom = :nom AND id <> COALESCE(:id, 0)" )
	boolean verifierUnicitePseudo( String nom, Long id );

	@Query( "SELECT COUNT(*)=0 FROM utilisateur WHERE email = :email AND id <> COALESCE(:id, 0)" )
	boolean verifierUniciteEmail( String email, Long id );
}
