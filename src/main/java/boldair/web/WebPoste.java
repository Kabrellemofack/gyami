package boldair.web;

import boldair.dao.DaoPoste;
import boldair.data.Poste;
import boldair.util.Alert;
import boldair.util.Paging;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/poste")
public class WebPoste {

    @Autowired
    private DaoPoste daoPoste;

    @ModelAttribute
    public Paging getPaging(@ModelAttribute("pagingPoste") Paging paging) {
        return paging;
    }

    // ------- Liste des postes avec pagination
    @GetMapping("/list")
    public String list(Paging paging, Model model) {
        Page<Poste> page = getPage(paging);

        model.addAttribute("list", page.getContent());
        model.addAttribute("totalItems", page.getTotalElements());
        model.addAttribute("totalPages", page.getTotalPages());
        return "poste/list";  // Retourne la vue des postes
    }

    // ------- Formulaire de création ou modification de poste
    @GetMapping("/form")
    public String edit(@RequestParam(required = false) Long id, Model model) {
        Poste poste;
        if (id == null) {
            poste = new Poste();  // Nouveau poste
        } else {
            poste = daoPoste.findById(id).orElseThrow(() -> new IllegalArgumentException("Poste introuvable"));
        }
        model.addAttribute("item", poste); // L'objet pour le formulaire
        return "poste/form";  // Retourne la vue de formulaire
    }

    // ------- Sauvegarde du poste
    @PostMapping("/form")
    public String save(@ModelAttribute("item") Poste poste, BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "poste/form";  // Si erreur, retourne au formulaire
        }
        daoPoste.save(poste);  // Sauvegarde le poste dans la base de données
        ra.addFlashAttribute("alert", new Alert(Alert.Color.SUCCESS, "Poste mis à jour avec succès"));
        return "redirect:/poste/list";  // Redirige vers la liste des postes
    }

    // ------- Suppression du poste
    @PostMapping("/delete")
    public String delete(@RequestParam Long id, Paging paging, Model model) {
        daoPoste.deleteById(id);  // Supprime le poste
        model.addAttribute("alert", new Alert(Alert.Color.SUCCESS, "Suppression effectuée avec succès"));
        return getListContent(paging, model);  // Recharge la liste avec pagination
    }

    // ------- Méthode auxiliaire pour la pagination
    private Page<Poste> getPage(Paging paging) {
        var pageable = PageRequest.of(paging.getPageNum() - 1, paging.getPageSize()); // Pagination 1-indexed

        Page<Poste> page;
        if (paging.getSearch() == null) {
            page = daoPoste.findAll(pageable);  // Si aucune recherche, tous les postes
        } else {
            // Si recherche, filtrer par nom ou horaire d'intervention
            page = daoPoste.findByNomContainingIgnoreCaseOrHoraireDinterventionContainingIgnoreCase(
                    paging.getSearch(), paging.getSearch(), pageable);
        }
        return page;
    }

    // ------- Chargement du contenu avec pagination
    private String getListContent(Paging paging, Model model) {
        Page<Poste> page = getPage(paging);
        model.addAttribute("list", page.getContent());
        model.addAttribute("totalItems", page.getTotalElements());
        model.addAttribute("totalPages", page.getTotalPages());
        return "poste/list :: #dynamic_view";  // Charge le contenu dynamique de la page
    }
}
