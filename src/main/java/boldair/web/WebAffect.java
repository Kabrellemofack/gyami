package boldair.web;

import boldair.dao.DaoAffect;
import boldair.data.Affect;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/affect")
public class WebAffect {

    private final DaoAffect affectDao;

    public WebAffect(DaoAffect affectDao) {
        this.affectDao = affectDao;
    }

    // ------- Affichage de la vue des affectations
    @GetMapping("/list")
    public String list(Model model) {
        List<Affect> list = affectDao.findAll();
        model.addAttribute("list", list);
        return "affect/list"; // Correspond à templates/affect/list.html
    }
}
