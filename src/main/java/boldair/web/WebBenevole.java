package boldair.web;

import boldair.dao.DaoBenevole;
import boldair.data.Benevole;
import boldair.util.Alert;
import boldair.util.Paging;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/benevole")
public class WebBenevole {

    @Autowired
    private DaoBenevole daoBenevole;
  
   
    @ModelAttribute
    public Paging getPaging(@ModelAttribute("pagingBenevole") Paging paging) {
        return paging;
    }

    // -------- Liste des bénévoles
    @GetMapping("/list")
    public String list(Paging paging, Model model) {
        Page<Benevole> page = getPage(paging);

        model.addAttribute("list", page.getContent());
        model.addAttribute("totalItems", page.getTotalElements());
        model.addAttribute("totalPages", page.getTotalPages());
        return "benevole/list";
    }

    // -------- Formulaire d'ajout / modification
    @GetMapping("/form")
    public String edit(@RequestParam(required = false)Long id, Model model) {
        Benevole benevole;
        if (id == null) {
            benevole = new Benevole();  // nouveau bénévole
        } else {
            benevole = daoBenevole.findById(id).orElseThrow(() -> new IllegalArgumentException("Bénévole introuvable"));
        }
        model.addAttribute("item", benevole);
        return "benevole/form";
    }
 // -------- Sauvegarde ou mise à jour
   
    // -------- Sauvegarde
    @PostMapping("/form")
    public String save(@ModelAttribute("item") Benevole benevole, BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "benevole/form";
        }
     // Laisser le trigger PostgreSQL générer le matricule à la création
        if (benevole.getId() == null) {
            benevole.setMatricule(null);
        }
        daoBenevole.save(benevole);

        // Recharger le bénévole complet avec matricule
        Optional<Benevole> saved = daoBenevole.findById(benevole.getId());
        if (saved.isPresent()) {
            benevole = saved.get();
        }

        ra.addFlashAttribute("alert", new Alert(Alert.Color.SUCCESS, "Bénévole enregistré avec succès. Matricule : " + benevole.getMatricule()));
        return "redirect:/benevole/list";
    }

    /*
    @PostMapping("/form")
    public String save(@ModelAttribute("item") Benevole benevole, BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "benevole/form";
        }
        daoBenevole.save(benevole);
      
        ra.addFlashAttribute("alert", new Alert(Alert.Color.SUCCESS, "Bénévole enregistré avec succès"));
        return "redirect:/benevole/list";
    }
*/
    // -------- Suppression
    @PostMapping("/delete")
    public String delete(@RequestParam Long id, Paging paging, Model model) {
        daoBenevole.deleteById(id);
        model.addAttribute("alert", new Alert(Alert.Color.SUCCESS, "Suppression réussie"));
        return getListContent(paging, model);
    }


    // -------- Méthodes auxiliaires
    private Page<Benevole> getPage(Paging paging) {
        var pageable = PageRequest.of(paging.getPageNum() - 1, paging.getPageSize());

        if (paging.getSearch() == null || paging.getSearch().isBlank()) {
            return daoBenevole.findAll(pageable);
        } else {
            return daoBenevole.findByNomContainingIgnoreCaseOrEmailContainingIgnoreCase(
                    paging.getSearch(), paging.getSearch(), pageable);
        }
    }

    private String getListContent(Paging paging, Model model) {
        Page<Benevole> page = getPage(paging);
        model.addAttribute("list", page.getContent());
        model.addAttribute("totalItems", page.getTotalElements());
        model.addAttribute("totalPages", page.getTotalPages());
        return "benevole/list :: #dynamic_view";
    }
}
