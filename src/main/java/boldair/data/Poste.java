package boldair.data;

import java.util.HashSet;
import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table( "poste" ) // Correspond à la table 'poste' de la base de données
public class Poste {

	@Id

	private Integer	id;
	private String	nom;

	@Column( value = "horaire_d_intervention" )
	private String horaireDintervention;

	@Column( value = "nombre_de_places" )
	private Integer nombreDePlaces;

	
	/*  @ManyToMany
	    @JoinTable(
	        name = "poste_benevole",
	        joinColumns = @JoinColumn(name = "id"),
	        inverseJoinColumns = @JoinColumn(name = "matricule")
	    )
	    private Set<Benevole> benevoles = new HashSet<>();
	*/
	  // Constructeurs, getters et setters
	public Poste() {
	}

	public Poste( Integer id, String nom, Integer nombreDePlaces, String horaireDintervention ) {
		this.id = id;
		this.nom = nom;
		this.nombreDePlaces = nombreDePlaces;
		this.horaireDintervention = horaireDintervention;
	}

	public Integer getId() {
		return id;
	}

	public void setId( Integer id ) {
		this.id = id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom( String nom ) {
		this.nom = nom;
	}

	public Integer getNombreDePlaces() {
		return nombreDePlaces;
	}

	public void setNombreDePlaces( Integer nombreDePlaces ) {
		this.nombreDePlaces = nombreDePlaces;
	}

	public String getHoraireDintervention() {
		return horaireDintervention;
	}

	public void setHoraireDintervention( String horaireDintervention ) {
		this.horaireDintervention = horaireDintervention;
	}
	// Méthode pour ajouter un bénévole et décrémenter les places disponibles
    public boolean ajouterBenevole(Benevole benevole) {
        if (nombreDePlaces > 0) {
            benevole.add(benevole);
            nombreDePlaces--;
            return true;
        }
        return false;
    }
    
    // Méthode pour retirer un bénévole et incrémenter les places disponibles
    public boolean retirerBenevole(Benevole benevole) {
        if (benevole.remove(benevole)) {
            nombreDePlaces++;
            return true;
        }
        return false;
    }
}
