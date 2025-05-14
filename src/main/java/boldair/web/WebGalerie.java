package boldair.web;

import boldair.dao.DaoGalerie;
import boldair.data.Galerie;
import boldair.util.Alert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/galerie")
public class WebGalerie {

    @Autowired
    private DaoGalerie daoGalerie;

    @GetMapping("/list")
    public String list(@RequestParam(required = false) String section, Model model) {
        var images = (section != null) ? daoGalerie.findByNomSection(section) : daoGalerie.findAll();
        model.addAttribute("list", images);
        model.addAttribute("section", section);
        return "galerie/list";
    }

    @GetMapping("/form")
    public String form(@RequestParam(required = false) Long id, Model model) {
        Galerie g = (id == null) ? new Galerie() : daoGalerie.findById(id).orElse(new Galerie());
        model.addAttribute("item", g);
        return "galerie/form";
    }

    @PostMapping("/form")
    public String save(@ModelAttribute("item") Galerie galerie, BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) return "galerie/form";
        daoGalerie.save(galerie);
        ra.addFlashAttribute("alert", new Alert(Alert.Color.SUCCESS, "Image enregistrée avec succès."));
        return "redirect:/galerie/list";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Long id, RedirectAttributes ra) {
        daoGalerie.deleteById(id);
        ra.addFlashAttribute("alert", new Alert(Alert.Color.SUCCESS, "Image supprimée."));
        return "redirect:/galerie/list";
    }
}

