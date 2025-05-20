/**package boldair.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import boldair.data.Actualite;

public interface DaoActualite extends CrudRepository<Actualite, Long>, PagingAndSortingRepository<Actualite, Long> {

	Actualite findByTitreActualite( String TitreActualite );

	Page<Actualite> findByPseudoContainingIgnoreCase( String search, Pageable pageable );
	
	Page<Actualite> findByTitreActualiteContainingIgnoreCaseOrderByTitreActualite( String search,
			String search2, Pageable pageable );
	
	@Query("SELECT COUNT(*)=0 FROM actualite WHERE titreActualite = :titreActualite AND idAdmin <> COALESCE(:id, 0)")
	boolean verifierUnicitePseudo( String pseudo, Long id );



}
*/
