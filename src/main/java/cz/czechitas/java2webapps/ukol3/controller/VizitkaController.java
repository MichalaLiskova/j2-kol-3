package cz.czechitas.java2webapps.ukol3.controller;

import cz.czechitas.java2webapps.ukol3.entity.Vizitka;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

/**
 * Kontroler obsluhující zobrazování vizitek.
 */
@Controller
public class VizitkaController {
    private List<Vizitka> vizitky = List.of(
            new Vizitka("Magdaléna Dobromila", "Pat a Mat s.r.o.", "Pražská 84", "28101 Velim", "patamat@patamat.cz", "777853984", "www.pataamat.net"),
            new Vizitka("Jakub Vtipný", "Horses a.s.", "Hluboš 149", "26222 Hluboš", "horses@horses.cz", "604777950", ""),
            new Vizitka("Jarmila Vzpurná", "CHS Shipperke", "Zahořany 37", "25401 Okrouhlo Zahořany", "", "605255409", ""),
            new Vizitka("Štěpán Kostelecký", "Cat Axis s.r.o.", "Papírníkova 616", "14000 Praha 4", "", "", "cataxis.com")
    );


    @GetMapping("/")
    public ModelAndView seznam() {
        ModelAndView modelAndView = new ModelAndView("seznam");
        modelAndView.addObject("seznamVizitek", vizitky);
        return modelAndView;
    }

    @GetMapping("/detail/{id}")
    public ModelAndView detail(@PathVariable int id) {
        ModelAndView modelAndView = new ModelAndView("detail");
        modelAndView.addObject("vizitka", vizitky.get(id));
        return modelAndView;
    }


}
