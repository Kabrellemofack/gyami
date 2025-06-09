package boldair.data;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
@Table( "benevole" )
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode( of = { "id" } )
public class Benevole {
@Id
private Long id;
@Column( value = "matricule" )
private String matricule;
@Column( value = "nom" )
private String nom;
@Column( value = "prenom" )
private String prenom;
@Column( value = "date_naissance" )
private LocalDate dateNaissance;
@Column( value = "telephone" )
private String telephone;
@Column( value = "mail" )
private String email;
@Column( value = "type_benevole" )
private Boolean typeBenevole;
public boolean remove( Benevole benevole ) {
// TODO Auto-generated method stub
return false;
}
public void add( Benevole benevole ) {
// TODO Auto-generated method stub
}
}
