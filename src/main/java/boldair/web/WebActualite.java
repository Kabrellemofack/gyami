package boldair.web;
/**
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

import boldair.dao.DaoActualite;
import boldair.dao.DaoCompte;
import boldair.data.Actualite;
import boldair.data.Compte;
import boldair.util.Alert;
import boldair.util.Paging;
import jakarta.annotation.security.RolesAllowed;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RolesAllowed( "ADMIN" )
@RequestMapping( "/actualite" )
@SessionAttributes( "pagingActualite" )
public class WebActualite {

	// -------
	// Composants injectés
	// -------

	private final DaoActualite			daoActualite;
	private final PasswordEncoder	encoder;

	// -------
	// Attributs de session
	// -------

	@ModelAttribute
	public Paging getPaging( @ModelAttribute( "pagingActualite" ) Paging paging ) {
		return paging;
	}

	// -------
	// Endpoints
	// -------

	// -------
	// listContent()

	@PostMapping( "/list/content" )
	public String getListContent( Paging paging, Model model ) {

		var page = getPage( paging );

		// Si la n° de page demandé est > au nombre total, on affiche la dernière page
		if ( paging.getPageNum() > page.getTotalPages() && page.getTotalPages() > 0 ) {
			paging.setPageNum( page.getTotalPages() );
			page = getPage( paging );
		}

		model.addAttribute( "list", page.getContent() );
		model.addAttribute( "totalItems", page.getTotalElements() );
		model.addAttribute( "totalPages", page.getTotalPages() );
		return "actualite/list :: #dynamic_view";

	}

	// -------
	// list() - GET

	@GetMapping( "/list" )
	public String list( Paging paging, Model model ) {

		getListContent( paging, model );
		return "actualite/list";

	}

	// -------
	// list() - POST

	@PostMapping( "/list" )
	public String list() {
		return "redirect:/actualite/list";
	}

	// -------
	// edit()

	/**@GetMapping( path = "/form" )
	public String edit( String idAdmin, Model model ) {

		Actualite item;
		if ( idAdmin == null ) {
			item = new Actualite();
		} else {
			item = daoActualite.findById( idAdmin ).get();
		}

		model.addAttribute( "item", item );
		return "actualite/form";

	}

	// -------
	// save()

	@PostMapping( "/form" )
	public String save(
			@ModelAttribute( "item" ) Actualite item,
			BindingResult result,
			RedirectAttributes ra ) {
		if ( result.hasErrors() ) {
			return "actualite/form";
		}

		if ( !item.getTitreActualite().isBlank() ) {
			//quelque chose a ajouter ici 
		}
		daoActualite.save( item );

		ra.addFlashAttribute( "alert", new Alert( Alert.Color.SUCCESS, "Mise à jour effectuée avec succès" ) );
		return "redirect:/actualite/list";

	}

	// -------
	// listContent()
/*
	@PostMapping( "/delete" )
	public String delete( String TitreActualite, Paging paging, Model model ) {

		daoActualite.deleteById( TitreActualite);
		model.addAttribute( "alert", new Alert( Alert.Color.SUCCESS, "Suppression effectuée avec succès" ) );
		return getListContent( paging, model );

	}
	// -------
	// Méthodes auxiliaires
	// ------

	private Page<Actualite> getPage( Paging paging ) {

		var pageable = PageRequest.of( paging.getPageNum() - 1, paging.getPageSize() );

		Page<Actualite> page = null;//modification a faire ici 
		if ( paging.getSearch() == null ) {
		//a ajouter en fonction de l'actualite que je vais chercher
		} else {
			page = daoActualite.findByTitreActualiteContainingIgnoreCaseOrderByTitreActualite(
					paging.getSearch(), paging.getSearch(), pageable );
		}

	 return page;

	}
	
}
*/
