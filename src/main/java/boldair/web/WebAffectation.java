package boldair.web;

import boldair.dao.DaoAffectation;
import boldair.dao.DaoBenevole;
import boldair.dao.DaoPoste;
import boldair.util.Alert;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalTime;

@Controller
@RequestMapping("/affectation")
public class WebAffectation {
    private final DaoAffectation dao;
    private final DaoBenevole daoBenevole;
    private final DaoPoste daoPoste;

    public WebAffectation(DaoAffectation dao, DaoBenevole daoBenevole, DaoPoste daoPoste) {
        this.dao = dao;
        this.daoBenevole = daoBenevole;
        this.daoPoste = daoPoste;
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("list", dao.findAll());
        model.addAttribute("benevoles", daoBenevole.findAll());
        model.addAttribute("postes", daoPoste.findAll());
        return "affectation/list";
    }

    @PostMapping("/add")
    public String add(@RequestParam Long idBenevole, @RequestParam Long idPoste, @RequestParam String horaire,LocalTime horaire1, RedirectAttributes ra) {
        dao.insert(idBenevole, idPoste, LocalTime.parse(horaire), horaire1);
        ra.addFlashAttribute("alert", new Alert(Alert.Color.SUCCESS, "Affectation enregistrée"));
        return "redirect:/affectation/list";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Long id, RedirectAttributes ra) {
        dao.delete(id);
        ra.addFlashAttribute("alert", new Alert(Alert.Color.SUCCESS, "Affectation supprimée"));
        return "redirect:/affectation/list";
    }
}