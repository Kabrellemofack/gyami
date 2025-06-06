package boldair.web;

import boldair.dao.DaoGalerie;
import boldair.data.Galerie;
import boldair.util.Alert;
import boldair.util.Paging;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Controller
@RequestMapping("/galerie")
public class WebGalerie {

    @Autowired
    private DaoGalerie daoGalerie;

    @ModelAttribute
    public Paging getPaging(@ModelAttribute("pagingGalerie") Paging paging) {
        return paging;
    }

    // ------- Liste des galeries
    @GetMapping("/list")
    public String list(Paging paging, Model model) {
        List<Galerie> list = (paging.getSearch() != null && !paging.getSearch().isEmpty())
                ? daoGalerie.findByNomSection(paging.getSearch())
                : daoGalerie.findAll();

        model.addAttribute("list", list);
        return "galerie/list";
    }

    // ------- Formulaire création / modification
    @GetMapping("/form")
    public String form(@RequestParam(required = false) Long id, Model model) {
        Galerie item = (id != null) ? daoGalerie.findById(id).orElse(new Galerie()) : new Galerie();
        model.addAttribute("item", item);
        return "galerie/form";
    }

    // ------- Sauvegarde de l'image
    @PostMapping("/form")
    public String save(@ModelAttribute("item") Galerie item,
                       @RequestParam("file") MultipartFile file,
                       BindingResult result,
                       RedirectAttributes ra) throws IOException {
        if (result.hasErrors()) {
            return "galerie/form";
        }

        // Téléversement du fichier image
        if (!file.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path uploadDir = Paths.get("C:\\projet\\boldair\\src\\main\\resources\\static\\images");

            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
            }

            Path filePath = uploadDir.resolve(fileName);
            file.transferTo(filePath.toFile());

            item.setCheminImage("/images/" + fileName); // utilisé dans le HTML
        }

        daoGalerie.save(item);
        ra.addFlashAttribute("alert", new Alert(Alert.Color.SUCCESS, "Image enregistrée avec succès."));
        return "redirect:/galerie/list";
    }

    // ------- Suppression d'une image
    @PostMapping("/delete")
    public String delete(@RequestParam Long id, Paging paging, Model model) {
        daoGalerie.deleteById(id);
        model.addAttribute("alert", new Alert(Alert.Color.SUCCESS, "Suppression effectuée avec succès"));
        return getListContent(paging, model);
    }

    // ------- Chargement dynamique de la liste
    private String getListContent(Paging paging, Model model) {
        List<Galerie> list = (paging.getSearch() != null && !paging.getSearch().isEmpty())
                ? daoGalerie.findByNomSection(paging.getSearch())
                : daoGalerie.findAll();

        model.addAttribute("list", list);
        return "galerie/list :: #dynamic_view";
    }
}
