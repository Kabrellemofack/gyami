package boldair.dao;
import java.sql.Time;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import boldair.data.Affect;
import boldair.data.Poste;
@Repository
public class  DaoAffect{

    private final JdbcTemplate jdbcTemplate;

	public DaoAffect( JdbcTemplate jdbcTemplate ) {
		
		this.jdbcTemplate = jdbcTemplate;
	}
	 public List<Affect> findAll() {
	        String sql = "SELECT * FROM affect";
	        return jdbcTemplate.query(sql, affectRowMapper);
	    }

	    private final RowMapper<Affect> affectRowMapper = (rs, rowNum) -> {
	        Affect affect = new Affect();
	        affect.setId(rs.getLong("occuper_id"));
	        affect.setMat(rs.getString("benevole_matricule"));
	        affect.setNom(rs.getString("benevole_nom"));
	        affect.setPrenom(rs.getString("benevole_prenom"));
	        affect.setPoste(rs.getString("poste_nom")); // poste_nom, comme dans ta vue SQL
	        affect.setType(rs.getBoolean("type_benevole"));
	        Time time = rs.getTime("horaire");
	        affect.setHoraire(time != null ? time.toLocalTime() : null);
	        return affect;
	    }; 
}
