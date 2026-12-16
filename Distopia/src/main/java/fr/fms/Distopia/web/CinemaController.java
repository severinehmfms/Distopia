package fr.fms.Distopia.web;

import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.CityService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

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
                        @RequestParam(name="page", defaultValue="0")int page,
                        @RequestParam(name="keyword", defaultValue="")String keyword,
                        @RequestParam(name="cityChoice", defaultValue="0")int cityChoice
    ){

        //On va récupérer la liste des catégories pour le choix de la catégorie
        List<City> cities = cityService.getAllCities();

        //Page<Cinema> cinemas = cinemaService.getCinemasByPage(page, 6);
        //On récupère la liste des cinémas qui correspondent aux critères de recherche
        Page<Cinema> cinemas = cinemaService.searchCinemas(keyword, page, 6, cityChoice);

        //On envoie au template la liste des cinémas
        model.addAttribute("listCinemas", cinemas);

        //On envoie au template le mot clé pour retourner sur la bonne page tout le temps
        model.addAttribute("keyword", keyword);

        //On envoie au template la liste des villes et la ville choisie du formulaire de recherche
        model.addAttribute("listCities", cities);
        model.addAttribute("cityChoice", cityChoice);
        return "cinemas"; //On renvoit sur le template cinemas.html
    }


    @PostMapping("/delete")
    public String deleteCinema(
            @RequestParam("id") Long id,
            @RequestParam(name="page", defaultValue="0")int page,
            @RequestParam(name="keyword", defaultValue="")String keyword,
            @RequestParam(name="cityChoice", defaultValue="0")int cityChoice,
            RedirectAttributes redirectAttributes
    ){

        //On supprime le cinéma
        cinemaService.deleteCinema(id);

        //On renvoie les informations de la page pour retourner sur la bonne page
        redirectAttributes.addAttribute("page",page);
        redirectAttributes.addAttribute("keyword", keyword);
        redirectAttributes.addAttribute("cityChoice", cityChoice);

        //On retourne sur la page index
        return "redirect:/index";
    }

    /**
     * Formulaire pour la création d'un cinéma (en GET)
     * @param model
     * @return
     */
    @GetMapping("/cinema")
    public String cinema(Model model,
                          @RequestParam(name="id", required=false) Long id,
                          @RequestParam(name="page", defaultValue="0")int page,
                          @RequestParam(name="keyword", defaultValue="")String keyword,
                          @RequestParam(name="cityChoice", defaultValue="0")int cityChoice
    ){

        //On va récupérer la liste des villes pour le choix de la ville
        List<City> cities = cityService.getAllCities();

        //On envoie au template le cinéma à créer
        model.addAttribute("cinema", new Cinema());

        //On envoie au template la liste des villes et la ville sélectionnée
        model.addAttribute("listCities", cities);

        //On envoie les informations de recherche pour retourner sur la bonne page après
        model.addAttribute("page", page);
        model.addAttribute("cityChoice", cityChoice);
        model.addAttribute("keyword", keyword);

        return "cinema";
    }

    /**
     * Formulaire pour la modification (en POST) d'un cinéma
     * @param model
     * @param id
     * @param page
     * @param keyword
     * @param cityChoice
     * @param redirectAttributes
     * @return
     */
    @PostMapping("/cinema")
    public String updateCinema(Model model,
                                @RequestParam("id") Long id,
                                @RequestParam(name="page", defaultValue="0")int page,
                                @RequestParam(name="keyword", defaultValue="")String keyword,
                                @RequestParam(name="cityChoice", defaultValue="0")int cityChoice,
                                RedirectAttributes redirectAttributes
    ){
        Cinema cinema;
        String error = "";
        //On récupère le cinéma par son id
        Optional<Cinema> cinemaOptional = cinemaService.getCinemaById(id);
        if (cinemaOptional.isPresent()){
            cinema = cinemaOptional.get();

            //On envoie au template le cinéma à créer
            model.addAttribute("cinema", cinema);
        }

        //On va récupérer la liste des villes pour le choix de la ville
        List<City> cities = cityService.getAllCities();

        //On envoie au template la liste des cinémas et le cinéma sélectionné
        model.addAttribute("listCities", cities);

        //On envoie les informations pour retourner sur la bonne page après
        model.addAttribute("page", page);
        model.addAttribute("cityChoice", cityChoice);
        model.addAttribute("keyword", keyword);

        return "cinema";
    }

    @PostMapping("/save")
    public String saveCinema(@ModelAttribute("cinema") @Valid Cinema cinema, BindingResult bindingResult,
                              @RequestParam(name="page", defaultValue="0")int page,
                              @RequestParam(name="keyword", defaultValue="")String keyword,
                              @RequestParam(name="cityChoice", defaultValue="0")int cityChoice,
                              RedirectAttributes redirectAttributes,
                              Model model //On remet le modèle pour en cas d'erreur pouvoir renvoyer des informations...
    ){

        //On vérifie si pas d'erreur dans le formulaire
        if (bindingResult.hasErrors()){
            //ATTENTION Il faut renvoyer aussi la liste des villes quand il y a une erreur sinon on perd la liste déroulante...
            //On va récupérer la liste des catégories pour le choix de la catégorie
            List<City> cities = cityService.getAllCities();

            //On envoie au template la liste des villes
            model.addAttribute("listCities", cities);

            // Informations de pagination et de recherche (mot clé et la ville sélectionnés pour la recherche)
            model.addAttribute("page", page);
            model.addAttribute("keyword", keyword);
            model.addAttribute("cityChoice", cityChoice);

            //Si on a au moins une erreur on retourne sur le formulaire
            return "cinema";
        }

        //On enregistre l'article (création ou modification)
        cinemaService.saveCinema(cinema);

        //On renvoie les informations pour la page
        redirectAttributes.addAttribute("page",page);
        redirectAttributes.addAttribute("keyword", keyword);
        redirectAttributes.addAttribute("cityChoice", cityChoice);

        redirectAttributes.addFlashAttribute("message","Sauvegarde effectuée avec succès. " + cinema.getName());

        //On redirige sur la page index
        return "redirect:/index";
    }



}
