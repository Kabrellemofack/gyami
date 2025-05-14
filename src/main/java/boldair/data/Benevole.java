package boldair.data;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;

import lombok.EqualsAndHashCode;
@EqualsAndHashCode( of = { "id" } )
public class Benevole {
	@Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String prenom;
    private String nom;
    private String telephone;
    private LocalDate dateNaissance;
    private String email;
    private Boolean permis; // true = oui, false = non
    private String numeroPermis;
    private String numero;
    private LocalDate date;
	public Benevole( Long id, String prenom, String nom, String telephone, LocalDate dateNaissance, String email,
			Boolean permis, String numeroPermis, String numero, LocalDate date ) {
		
		this.id = id;
		this.prenom = prenom;
		this.nom = nom;
		this.telephone = telephone;
		this.dateNaissance = dateNaissance;
		this.email = email;
		this.permis = permis;
		this.numeroPermis = numeroPermis;
		this.numero = numero;
		this.date = date;
	}
	public Long getId() {
		return id;
	}
	public void setId( Long id ) {
		this.id = id;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom( String prenom ) {
		this.prenom = prenom;
	}
	public String getNom() {
		return nom;
	}
	public void setNom( String nom ) {
		this.nom = nom;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone( String telephone ) {
		this.telephone = telephone;
	}
	public LocalDate getDateNaissance() {
		return dateNaissance;
	}
	public void setDateNaissance( LocalDate dateNaissance ) {
		this.dateNaissance = dateNaissance;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail( String email ) {
		this.email = email;
	}
	public Boolean getPermis() {
		return permis;
	}
	public void setPermis( Boolean permis ) {
		this.permis = permis;
	}
	public String getNumeroPermis() {
		return numeroPermis;
	}
	public void setNumeroPermis( String numeroPermis ) {
		this.numeroPermis = numeroPermis;
	}
	public String getNumero() {
		return numero;
	}
	public void setNumero( String numero ) {
		this.numero = numero;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate( LocalDate date ) {
		this.date = date;
	}
    
}
