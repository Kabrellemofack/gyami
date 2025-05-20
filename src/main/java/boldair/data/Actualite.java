/**package boldair.data;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of= {"id_actualite"})
public class Actualite {

	// -------
	// Champs
	// -------
	@Id
	private Long idAdmin;
	@Transient
	private String titreActualite;
	private String description;
	private String matricule;
}
*/