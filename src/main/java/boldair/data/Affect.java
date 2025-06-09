package boldair.data;

import java.sql.Time;
import java.time.LocalTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table("affect")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Affect {

	@Column("occuper_id")
	@Id
	public Long id;
	@Column("benevole_matricule")
	public String mat ;
	@Column( "benevole_nom")
	public String nom;
	@Column("benevole_prenom")
	public String prenom ;
	@Column("benevole_poste")
	public String poste ;
	@Column("type_benevole")
	public boolean type;
	public LocalTime horaire;
	
	
	
	
}
