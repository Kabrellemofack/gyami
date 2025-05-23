package boldair.data;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("benevole")
public class Benevole {
	@Id
	@Column(value = "id")
	private long id;
	
	 @Column(value = "matricule")
	 private String matricule;
	

	 @Column(value = "nom")
    private String nom;

	 @Column(value = "prenom")
    private String prenom;
	 @Column(value ="date_naissance") 
	 private LocalDate dateNaissance;
	 @Column(value = "telephone")
    private String telephone;
	 @Column(value = "mail")
	 private String email;
	 @Column(value = "type_benevole")
   
    private Boolean typeBenevole;
	 public Benevole() {
		 
	 }
	// @ManyToMany(mappedBy = "benevole")
	   // private Set<Poste> postse = new HashSet<>();
	 
	public Benevole( Long id, String matricule, String nom, String prenom, LocalDate dateNaissance, String telephone, String email,
			Boolean typeBenevole ) {
		super();
		this.id = id;
		this.matricule = matricule;
		this.nom = nom;
		this.prenom = prenom;
		this.dateNaissance = dateNaissance;
		this.telephone = telephone;
		this.email = email;
		this.typeBenevole = typeBenevole;
	}
	public String getMatricule() {
		return matricule;
	}
	public void setMatricule( String matricule ) {
		this.matricule = matricule;
		
	}
	public String getNom() {
		return nom;
	}
	public void setNom( String nom ) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom( String prenom ) {
		this.prenom = prenom;
	}
	public LocalDate getDateNaissance() {
		return dateNaissance;
	}
	public void setDateNaissance( LocalDate dateNaissance ) {
		this.dateNaissance = dateNaissance;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone( String telephone ) {
		this.telephone = telephone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail( String email ) {
		this.email = email;
	}
	public Boolean getTypeBenevole() {
		return typeBenevole;
	}
	public void setTypeBenevole( Boolean typeBenevole ) {
		this.typeBenevole = typeBenevole;
	}
	public boolean remove( Benevole benevole ) {
		// TODO Auto-generated method stub
		return false;
	}
	public void add( Benevole benevole ) {
		// TODO Auto-generated method stub
		
	}


    
}