package boldair.web;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import boldair.dao.DaoUtilisateur;
import boldair.data.Utilisateur;
import boldair.util.Alert;
import boldair.util.Paging;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping( "/utilisateur" )
@SessionAttributes( "pagingUtilisateur" )
public class WebUtilisateur {

	private final DaoUtilisateur	daoUtilisateur;
	private final PasswordEncoder	encoder;

	@ModelAttribute
	public Paging getPaging( @ModelAttribute( "pagingUtilisateur" ) Paging paging ) {
		return paging;
	}

	// Affiche la page de la liste des utilisateurs
	@GetMapping( "/list" )
	public String list( Paging paging, Model model ) {
		getListContent( paging, model );
		return "utilisateur/list";
	}

	// Gère les requêtes AJAX pour la pagination et la recherche
	@PostMapping( "/list/content" )
	public String getListContent( Paging paging, Model model ) {
		var page = getPage( paging );

		if ( paging.getPageNum() > page.getTotalPages() && page.getTotalPages() > 0 ) {
			paging.setPageNum( page.getTotalPages() );
			page = getPage( paging );
		}

		model.addAttribute( "list", page.getContent() );
		model.addAttribute( "totalItems", page.getTotalElements() );
		model.addAttribute( "totalPages", page.getTotalPages() );
		return "utilisateur/list :: #dynamic_view";
	}

	// Affiche le formulaire de création ou de modification d'utilisateur
	@GetMapping( "/form" )
	public String edit( Long id, Model model ) {
		Utilisateur item;
		if ( id == null ) {
			item = new Utilisateur();
		} else {
			item = daoUtilisateur.findById( id ).orElse( null );
			if ( item != null ) {
				item.setMotdepasse( "" );
			}
		}
		model.addAttribute( "item", item );
		return "utilisateur/form";
	}

	// Affiche le formulaire d'inscription pour un nouvel utilisateur
	@GetMapping( "/register" )
	public String afficherFormulaireInscription( Model model ) {
		model.addAttribute( "item", new Utilisateur() );
		return "public/form";
	}

	// Sauvegarde les données du formulaire
	@PostMapping( "/form" )
	public String save( @ModelAttribute( "item" ) Utilisateur item,
			BindingResult result,
			RedirectAttributes ra ) {

		if ( !daoUtilisateur.verifierUniciteNom( item.getNom(), item.getIdU() ) ) {
			result.rejectValue( "nom", "", "Ce nom d'utilisateur est déjà utilisé" );
		}

		if ( !daoUtilisateur.verifierUniciteEmail( item.getEmail(), item.getIdU() ) ) {
			result.rejectValue( "email", "", "Cet e-mail est déjà utilisé" );
		}

		if ( result.hasErrors() ) {
			return "utilisateur/formulaire_inscription"; // Redirige vers le formulaire d'inscription en cas d'erreur
		}

		if ( !item.getMotdepasse().isBlank() ) {
			item.setMotdepasse( encoder.encode( item.getMotdepasse() ) );
		} else if ( item.getIdU() != null ) {
			String oldPassword = daoUtilisateur.findById( item.getIdU() ).get().getMotdepasse();
			item.setMotdepasse( oldPassword );
		}

		daoUtilisateur.save( item );

		ra.addFlashAttribute( "alert", new Alert( Alert.Color.SUCCESS, "Mise à jour effectuée avec succès" ) );
		return "redirect:/public/acceuil";
	}

	// Supprime un utilisateur
	@PostMapping( "/delete" )
	public String delete( Long id, Paging paging, Model model ) {
		daoUtilisateur.deleteById( id );
		model.addAttribute( "alert", new Alert( Alert.Color.SUCCESS, "Suppression effectuée avec succès" ) );
		return getListContent( paging, model );
	}

	// Méthode auxiliaire pour la pagination et la recherche
	private Page<Utilisateur> getPage( Paging paging ) {
		var					pageable	= PageRequest.of( paging.getPageNum() - 1, paging.getPageSize() );
		Page<Utilisateur>	page;
		if ( paging.getSearch() == null || paging.getSearch().isBlank() ) {
			page = daoUtilisateur.findAllByOrderByNom( pageable );
		} else {
			page = daoUtilisateur.findByNomContainingIgnoreCaseOrEmailContainingIgnoreCaseOrderByNom(
					paging.getSearch(), paging.getSearch(), pageable );
		}
		return page;
	}
}
