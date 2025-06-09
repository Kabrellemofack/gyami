package boldair.dao;

import boldair.data.Affectation;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.util.List;

@Repository
public class DaoAffectation {
	private final JdbcTemplate jdbc;

	public DaoAffectation( JdbcTemplate jdbc ) {
		this.jdbc = jdbc;
	}

	public List<Affectation> findAll() {
		String sql = """
				    SELECT o.occuper_id, o.id AS id_benevole, o.id_1 AS id_poste, o.horaire,o.horaire1,
				           b.nom AS benevole_nom, b.prenom, b.type_benevole,
				           p.nom AS poste_nom, p.nombre_de_places, p.horaire_d_intervention
				    FROM ocuuper o
				    JOIN benevole b ON o.id = b.id
				    JOIN poste p ON o.id_1 = p.id
				""";

		return jdbc.query( sql, ( ResultSet rs, @SuppressWarnings( "unused" ) int rowNum ) -> {
			var a = new Affectation();
			a.setId( rs.getLong( "occuper_id" ) );
			a.setIdBenevole( rs.getLong( "id_benevole" ) );
			a.setIdPoste( rs.getLong( "id_poste" ) );

			var benevole = new boldair.data.Benevole();
			benevole.setNom( rs.getString( "benevole_nom" ) );
			benevole.setPrenom( rs.getString( "prenom" ) );
			benevole.setTypeBenevole( rs.getBoolean( "type_benevole" ) );
			a.setBenevole( benevole );

			var poste = new boldair.data.Poste();
			// var affect =new boldair.data.Affectation();
			poste.setNom( rs.getString( "poste_nom" ) );
			poste.setNombreDePlaces( rs.getInt( "nombre_de_places" ) );
			a.setHoraire( rs.getTime( "horaire" ).toLocalTime() );
			a.setHoraire1( rs.getTime( "horaire1" ).toLocalTime() );
			// poste.setHoraireDintervention(rs.getString("horaire_d_intervention"));
			a.setPoste( poste );

			return a;
		} );
	}

	public void insert( Long idBenevole, Long idPoste, java.time.LocalTime horaire, java.time.LocalTime horaire1 ) {
		jdbc.update( "INSERT INTO ocuuper (id, id_1, horaire,horaire1) VALUES (?, ?, ?,?)", idBenevole, idPoste,
				horaire, horaire1 );
		jdbc.update( "UPDATE poste SET nombre_de_places = nombre_de_places - 1 WHERE id = ? AND nombre_de_places > 0",
				idPoste );
	}

	public void delete( Long id ) {
		jdbc.update( """
				    UPDATE poste
				    SET nombre_de_places = nombre_de_places + 1
				    WHERE id = (SELECT id_1 FROM ocuuper WHERE occuper_id = ?)
				""", id );
		jdbc.update( "DELETE FROM ocuuper WHERE occuper_id = ?", id );
	}

	public void modifier( Long idBenevole, Long idPoste, java.time.LocalTime horaire, java.time.LocalTime horaire1 ) {

		jdbc.update( """
				UPDATE  ocuuper
				SET idBenevole =:idBenevole,idPoste =:idPoste,horaire =:horaire,horaire1 =:horaire1
				""", idBenevole, idPoste,
				horaire, horaire1 );
		jdbc.update( "UPDATE poste SET nombre_de_places = nombre_de_places - 1 WHERE id = ? AND nombre_de_places > 0",
				idPoste );
	}
}
