package fr.fms.Distopia.web;

import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.CityService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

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

    /*
    @GetMapping("/index")
    public String index(Model model){
        List<Cinema> cinemas = cinemaService.getAllCinemas();

        model.addAttribute("listCinemas", cinemas);
        return "cinemas";
    }*/


    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name="page", defaultValue="0")int page
                       // @RequestParam(name="keyword", defaultValue="")String keyword,
                       // @RequestParam(name="cityChoice", defaultValue="0")int cityChoice
    ){

        //On va récupérer la liste des catégories pour le choix de la catégorie
        List<City> cities = cityService.getAllCities();

        Page<Cinema> cinemas = cinemaService.getCinemasByPage(page, 6);
        //On récupère la liste des cinémas qui correspondent aux critères de recherche
        //Page<Cinema> cinemas = cinemaService.searchCinemas(keyword, page, 5, cityChoice);

        //On envoie au template la liste des cinémas
        model.addAttribute("listCinemas", cinemas);

        //On envoie au template le mot clé pour retourner sur la bonne page tout le temps
        //model.addAttribute("keyword", keyword);

        //On envoie au template la liste des villes et la ville choisie du formulaire de recherche
        model.addAttribute("listCities", cities);
        //model.addAttribute("cityChoice", cityChoice);

        model.addAttribute("cityChoice", "");
        model.addAttribute("keyword", "");

        return "cinemas"; //On renvoit sur le template cinemas.html
    }

}
