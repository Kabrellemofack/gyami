package boldair.web;

import boldair.dao.DaoParticipant;
import boldair.data.Participant;
import boldair.data.ParticipantWrapper;
import boldair.util.Alert;
import boldair.util.Paging;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping( "/Participant" )
public class WebParticipant {

	@Autowired
	private DaoParticipant daoParticipant;

	@ModelAttribute( "pagingParticipant" )
	public Paging getPaging( Paging paging ) {
		if ( paging == null ) {
			paging = new Paging(); // Initialisation par défaut si null
		}
		return paging;
	}

	// -------- Liste des participants
	@GetMapping( "/list" )
	public String list( @ModelAttribute( "pagingParticipant" ) Paging paging, Model model ) {
		Page<Participant> page = getPage( paging );

		model.addAttribute( "list", page.getContent() );
		model.addAttribute( "totalItems", page.getTotalElements() );
		model.addAttribute( "totalPages", page.getTotalPages() );
		return "Participant/list";
	}

	// -------- Formulaire d'ajout / modification

	@GetMapping( "/form" )
	public String edit( @RequestParam( value = "id", required = false ) Long id, Model model ) {
		ParticipantWrapper wrapper = new ParticipantWrapper();

		if ( id != null ) {
			Optional<Participant>	optionalP1	= daoParticipant.findById( id );
			Optional<Participant>	optionalP2	= daoParticipant.findById( id + 1 );

			if ( optionalP1.isPresent() && optionalP2.isPresent() ) {
				wrapper.setParticipant1( optionalP1.get() );
				wrapper.setParticipant2( optionalP2.get() );
				model.addAttribute( "item", wrapper );
				return "Participant/form";
			} else {
				model.addAttribute( "messageErreur", "Participant introuvable : " );
				if ( optionalP1.isEmpty() ) {
					model.addAttribute( "messageErreur", "Participant 1 introuvable (id = " + id + ")" );
				}
				if ( optionalP2.isEmpty() ) {
					model.addAttribute( "messageErreur", "Participant 2 introuvable (id = " + ( id + 1 ) + ")" );
				}
				return "Participant/erreur"; // crée cette page HTML
			}

		} else {
			// cas sans ID : création de 2 nouveaux participants
			wrapper.setParticipant1( new Participant() );
			wrapper.setParticipant2( new Participant() );
			model.addAttribute( "item", wrapper );
			return "Participant/form";
		}
	}

	private boolean typeFichierValide( MultipartFile fichier ) {
		String nom = fichier.getOriginalFilename().toLowerCase();
		return nom.endsWith( ".pdf" ) || nom.endsWith( ".jpg" ) || nom.endsWith( ".jpeg" )
				|| nom.endsWith( ".png" ) || nom.endsWith( ".doc" ) || nom.endsWith( ".docx" );
	}

	// methode d'enregistrement des fichiers
	private void enregistrerFichiers( Participant participant ) {
		MultipartFile[] fichiers = participant.getPieceJointes();
		if ( fichiers == null || fichiers.length == 0 )
			return;

		StringBuilder liens = new StringBuilder();
		for ( MultipartFile fichier : fichiers ) {
			if ( fichier != null && !fichier.isEmpty() && typeFichierValide( fichier ) ) {
				String lienFichier = "/fichiers/" + fichier.getOriginalFilename();
				liens.append( lienFichier ).append( "," );
			}
		}
		participant.setFichiers( liens.toString() );
	}

	// -------- Sauvegarde ou mise à jour
	@PostMapping( "/form" )
	public String save( @ModelAttribute( "item" ) ParticipantWrapper wrapper, RedirectAttributes ra ) {

		Participant	participant1	= wrapper.getParticipant1();
		Participant	participant2	= wrapper.getParticipant2();

		// Vérifications
		if ( participant1.getNom() == null || participant1.getNom().isBlank() ) {
			ra.addFlashAttribute( "alert",
					new Alert( Alert.Color.DANGER, "Le nom du Participant 1 est obligatoire." ) );
			return "Participant/form";
		}
		if ( participant1.getEmail() == null || !participant1.getEmail().contains( "@" ) ) {
			ra.addFlashAttribute( "alert",
					new Alert( Alert.Color.DANGER, "L'email du Participant 1 doit être valide." ) );
			return "Participant/form";
		}
		if ( participant2.getNom() == null || participant2.getNom().isBlank() ) {
			ra.addFlashAttribute( "alert",
					new Alert( Alert.Color.DANGER, "Le nom du Participant 2 est obligatoire." ) );
			return "Participant/form";
		}
		if ( participant2.getEmail() == null || !participant2.getEmail().contains( "@" ) ) {
			ra.addFlashAttribute( "alert",
					new Alert( Alert.Color.DANGER, "L'email du Participant 2 doit être valide." ) );
			return "Participant/form";
		}

		// Enregistrement des fichiers
		try {
			enregistrerFichiers( participant1 );
			enregistrerFichiers( participant2 );
		} catch ( Exception e ) {
			ra.addFlashAttribute( "alert",
					new Alert( Alert.Color.DANGER, "Erreur lors de l’enregistrement des fichiers." ) );
			return "Participant/form";
		}

		// Sauvegarde
		daoParticipant.save( participant1 );
		daoParticipant.save( participant2 );

		ra.addFlashAttribute( "alert", new Alert( Alert.Color.SUCCESS, "Participants enregistrés avec succès." ) );
		return "redirect:/Participant/list";
	}

	// -------- Suppression
	@PostMapping( "/delete" )
	public String delete( @RequestParam( "id" ) Long id,
			@ModelAttribute( "pagingParticipant" ) Paging paging,
			Model model ) {
		// Vérifie si le participant existe
		if ( !daoParticipant.existsById( id ) ) {
			model.addAttribute( "alert", new Alert( Alert.Color.DANGER, "Participant " + id + " introuvable" ) );
			return getListContent( paging, model );
		}

		try {
			daoParticipant.deleteById( id );
			model.addAttribute( "alert", new Alert( Alert.Color.SUCCESS, "Suppression réussie" ) );
		} catch ( Exception e ) {
			model.addAttribute( "alert", new Alert( Alert.Color.DANGER, "Erreur lors de la suppression" ) );
		}

		return getListContent( paging, model );
	}

	// -------- Méthodes auxiliaires
	private Page<Participant> getPage( Paging paging ) {
		var pageable = PageRequest.of( paging.getPageNum() - 1, paging.getPageSize() );

		if ( paging.getSearch() == null || paging.getSearch().isBlank() ) {
			return daoParticipant.findAll( pageable );
		} else {
			return daoParticipant.findByNomContainingIgnoreCaseOrEmailContainingIgnoreCase(
					paging.getSearch(), paging.getSearch(), pageable );
		}
	}

	private String getListContent( Paging paging, Model model ) {
		Page<Participant> page = getPage( paging );
		model.addAttribute( "list", page.getContent() );
		model.addAttribute( "totalItems", page.getTotalElements() );
		model.addAttribute( "totalPages", page.getTotalPages() );
		return "Participant/list :: #dynamic_view";
	}
}
