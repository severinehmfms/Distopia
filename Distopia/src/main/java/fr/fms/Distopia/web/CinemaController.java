package fr.fms.Distopia.web;

import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.CityService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class CinemaController {
    private final CinemaService cinemaService;
    private final CityService cityService;

    //Injection des dépendances
    public CinemaController(CinemaService cinemaService, CityService cityService) {
        this.cinemaService = cinemaService;
        this.cityService = cityService;
    }

    @GetMapping("/index")
    public String index(Model model){
        List<Cinema> cinemas = cinemaService.getAllCinemas();

        model.addAttribute("listCinemas", cinemas);
        return "cinemas";
    }

}
