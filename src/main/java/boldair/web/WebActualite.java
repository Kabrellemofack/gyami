package boldair.web;

import boldair.dao.DaoActualite;
import boldair.data.Actualite;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping( "/actualite" )
public class WebActualite {

	@Autowired
	private DaoActualite daoActualite;

	@GetMapping( "/form" )
	public String showForm( @RequestParam( value = "id", required = false ) Long id, Model model ) {
		Actualite actualite = ( id != null ) ? daoActualite.findById( id ).orElse( new Actualite() ) : new Actualite();
		model.addAttribute( "actualite", actualite );
		return "actualite/form";
	}

	@PostMapping( "/save" )
	public String saveActualite( @ModelAttribute( "actualite" ) Actualite actualite, Model model ) {
		daoActualite.save( actualite );
		return "redirect:/actualite/list";
	}

	@GetMapping( "/delete" )
	public String deleteActualite( @RequestParam( "id" ) Long id ) {
		daoActualite.deleteById( id );
		return "redirect:/actualite/list";
	}

	@GetMapping( "/list" )
	public String listActualites( Model model ) {
		List<Actualite> actualites = daoActualite.findAll();
		model.addAttribute( "actualites", actualites );
		return "actualite/list";
	}

	@GetMapping( "/public" )
	public String showPublicActualites( Model model ) {
		List<Actualite> actualites = daoActualite.findAll();
		model.addAttribute( "actualites", actualites );
		return "actualite/public";
	}
}
