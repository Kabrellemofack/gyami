package boldair.data;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.web.multipart.MultipartFile;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Table( "participant" )
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode( of = { "id" } )
public class Participant {
	@Id
	private Long	id;
	@Column( value = "matricule" )
	private String	matricule;

	@Column( value = "nom" )
	private String nom;

	@Column( value = "prenom" )
	private String prenom;

	@Column( value = "date_naissance" )
	private LocalDate		dateNaissance;
	@Column( value = "tel" )

	private String			telephone;
	@Column( value = "mail" )

	private String			email;
	@Column( value = "categorie" )

	private String			categorie;
	@Column( value = "adresse" ) // Ajout de la propriété adresse
	private String			adresse;
	@Column( value = "numero_depuce" )

	private int				numeroDepuce;
	@Transient
	private MultipartFile[]	pieceJointes;
	@Column( value = "fichiers" )
	private String			Fichiers;
}
