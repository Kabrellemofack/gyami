package boldair.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import boldair.data.Utilisateur; // Assurez-vous que cette importation est correcte

@Controller
public class WebPublic {

	// --- Endpoints pour les pages publiques ---

	@GetMapping( "/" )
	public String home() {
		// Retourne le fichier src/main/resources/templates/public/accueil.html
		return "public/accueil";
	}

	@GetMapping( "/mentions-legales" )
	public String mentionsLegales() {
		// Retourne le fichier src/main/resources/templates/public/mentions-legales.html
		return "public/mentions-legales";
	}

	@GetMapping( "/qui-sommes-nous" )
	public String quiSommesNous() {
		// Retourne le fichier src/main/resources/templates/public/qui-sommes-nous.html
		return "public/qui-sommes-nous";
	}

	@GetMapping( "/politique-confidentialite" )
	public String politiqueConfidentialite() {
		// Retourne le fichier
		// src/main/resources/templates/public/politique-confidentialite.html
		return "public/politique-confidentialite";
	}

	@GetMapping( "/actualite" )
	public String actualite() {
		// Retourne le fichier src/main/resources/templates/public/actualite.html
		return "public/actualite";
	}

	// --- Endpoints pour les formulaires ---

	@GetMapping( "/inscription" )
	public String inscription( Model model ) {
		// Crée un objet Utilisateur vide pour le formulaire
		model.addAttribute( "utilisateur", new Utilisateur() );
		// Renvoie le nom de la vue "form".
		// Spring cherchera le fichier src/main/resources/templates/public/form.html
		return "public/form";
	}
}
