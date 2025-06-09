package boldair.web;

import boldair.dao.DaoAffectation;
import boldair.dao.DaoBenevole;
import boldair.dao.DaoPoste;
import boldair.data.Poste;
import boldair.util.Alert;
import boldair.util.Paging;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalTime;

@Controller
@RequestMapping( "/affectation" )
public class WebAffectation {
	private final DaoAffectation	dao;
	private final DaoBenevole		daoBenevole;
	private final DaoPoste			daoPoste;

	@ModelAttribute
	public Paging getPaging( @ModelAttribute( "pagingBenevole" ) Paging paging ) {
		return paging;
	}

	public WebAffectation( DaoAffectation dao, DaoBenevole daoBenevole, DaoPoste daoPoste ) {
		this.dao = dao;
		this.daoBenevole = daoBenevole;
		this.daoPoste = daoPoste;
	}

	@GetMapping( "/list" )
	public String list( Model model ) {
		model.addAttribute( "list", dao.findAll() );
		model.addAttribute( "benevoles", daoBenevole.findAll() );
		model.addAttribute( "postes", daoPoste.findAll() );
		return "affectation/list";
	}

	@PostMapping( "/add" )
	public String add( @RequestParam Long idBenevole,
			@RequestParam Long idPoste,
			@RequestParam LocalTime horaire,
			@RequestParam LocalTime horaire1,
			RedirectAttributes ra ) {

		Poste poste = daoPoste.findById( idPoste ).orElse( null );

		if ( poste == null ) {
			ra.addFlashAttribute( "alert", new Alert( Alert.Color.DANGER, "Poste introuvable" ) );
			return "redirect:/affectation/list";
		}

		if ( horaire1.isBefore( horaire ) ) {
			ra.addFlashAttribute( "alert",
					new Alert( Alert.Color.WARNING, "L'heure de fin dois etre superieure à l'heure de debut" ) );
		}

		else {
			if ( poste.getNombreDePlaces() <= 0 ) {
				ra.addFlashAttribute( "alert", new Alert( Alert.Color.WARNING,
						"Nombre de places atteint pour ce poste ou verifiez vos horaires" ) );
			} else {
				dao.insert( idBenevole, idPoste, horaire, horaire1 );
				ra.addFlashAttribute( "alert", new Alert( Alert.Color.SUCCESS, "Affectation enregistrée" ) );
			}
		}
		return "redirect:/affectation/list";
	}

	@PostMapping( "/delete" )
	public String delete( @RequestParam Long id, RedirectAttributes ra ) {
		dao.delete( id );
		ra.addFlashAttribute( "alert", new Alert( Alert.Color.SUCCESS, "Affectation supprimée" ) );
		return "redirect:/affectation/list";
	}

	@PostMapping( "/modifier" )
	public String modifier( @RequestParam Long idBenevole, @RequestParam Long idPoste, @RequestParam String horaire,
			LocalTime horaire1, RedirectAttributes ra ) {
		dao.modifier( idBenevole, idPoste, LocalTime.parse( horaire ), horaire1 );
		;
		ra.addFlashAttribute( "alert", new Alert( Alert.Color.SUCCESS, "Affectation modifiée" ) );
		return "redirect:/affectation/list";
	}

}
