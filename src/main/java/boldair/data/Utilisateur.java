package boldair.data;

import java.sql.Date;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode( of = { "idU" } )
@Table( "utilisateur" )
public class Utilisateur {

	@Id
	@Column( "id" )
	private Long idU;

	@Column( "nom" )
	private String nom;

	@Column( "prenom" )
	private String prenom;

	@Column( "email" )
	private String email;

	@Column( "mot_de_passe" )
	private String motdepasse;

	@Column( "date_naissance" )
	private Date dateNaissance;
}
