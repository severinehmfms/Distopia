package fr.fms.Distopia.web;

import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.exceptions.CinemaExistsIntoCityException;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.CityService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Optional;

/**
 * Classe controleur pour les villes
 */
@Controller
public class CityController {
    private final CityService cityService;
    private final CinemaService cinemaService;

    /**
     * Constructeur avec injection des dépendances
     * @param cityService
     * @param cinemaService
     */
    public CityController(CityService cityService, CinemaService cinemaService) {
        this.cityService = cityService;
        this.cinemaService = cinemaService;
    }

    @GetMapping("/cities")
    public String showCities(Model model,
                        @RequestParam(name="pageCities", defaultValue="0")int pageCities
    ){

        //On va récupérer la liste des catégories pour le choix de la catégorie
        Page<City> cities = cityService.getCitiesByPage(pageCities, 5);

        //On envoie au template la liste des cinémas
        model.addAttribute("listCities", cities);

        return "cities"; //On renvoit sur le template cities.html
    }

    @PostMapping("/deleteCity")
    public String deleteCity(
            @RequestParam("id") Long id,
            @RequestParam(name="pageCities", defaultValue="0")int pageCities,
            RedirectAttributes redirectAttributes
    ){

        try {
            //On va vérifier si un cinéma appartient à cette ville , si oui on ne peut pas supprimer
            if (cinemaService.isExistCinemasByCity(id)){
                throw new CinemaExistsIntoCityException();
            }else{
                //Aucun cinéma relié à la ville, on peut la supprimer
                cityService.deleteCity(id);
            }

        }catch(CinemaExistsIntoCityException e) {
            //e.printStackTrace();
            //On renvoie le message d'erreur de l'exception au template
            redirectAttributes.addFlashAttribute("error",e.getMessage());
        }

        //On renvoie les informations de la page pour retourner sur la bonne page
        redirectAttributes.addAttribute("pageCities",pageCities);

        //On retourne sur la page des villes
        return "redirect:/cities";
    }

    /**
     * Formulaire pour la création d'une ville (en GET)
     * @param model
     * @return
     */
    @GetMapping("/city")
    public String city(Model model,
                         @RequestParam(name="id", required=false) Long id,
                         @RequestParam(name="pageCities", defaultValue="0")int pageCities
    ){


        //On envoie au template la ville à créer
        model.addAttribute("city", new City());

        //On envoie les informations de pagination pour retourner sur la bonne page après
        model.addAttribute("pageCities", pageCities);

        return "city";
    }


    /**
     * Formulaire pour la modification (en POST) d'une ville
     * @param model
     * @param id
     * @param page
     * @param keyword
     * @param cityChoice
     * @param redirectAttributes
     * @return
     */
    @PostMapping("/city")
    public String updateCity(Model model,
                               @RequestParam("id") Long id,
                               @RequestParam(name="pageCities", defaultValue="0")int pageCities,
                               RedirectAttributes redirectAttributes
    ){
        City city;
        //On récupère la ville par son id
        Optional<City> cityOptional = cityService.getCityById(id);
        if (cityOptional.isPresent()){
            city = cityOptional.get();

            //On envoie au template la ville à créer
            model.addAttribute("city", city);
        }

        //On envoie les informations de pagination pour retourner sur la bonne page après
        model.addAttribute("pageCities", pageCities);

        return "city";
    }

    @PostMapping("/saveCity")
    public String saveCity(@ModelAttribute("city") @Valid City city, BindingResult bindingResult,
                             @RequestParam(name="pageCities", defaultValue="0")int pageCities,
                             RedirectAttributes redirectAttributes,
                             Model model //On remet le modèle pour en cas d'erreur pouvoir renvoyer des informations...
    ){

        //On vérifie si pas d'erreur dans le formulaire
        if (bindingResult.hasErrors()){
            // Informations de pagination
            model.addAttribute("pageCities", pageCities);

            //Si on a au moins une erreur on retourne sur le formulaire
            return "city";
        }

        //On enregistre l'article (création ou modification)
        cityService.saveCity(city);

        //On renvoie les informations pour la page
        redirectAttributes.addAttribute("pageCities",pageCities);

        redirectAttributes.addFlashAttribute("message","Sauvegarde effectuée avec succès : " + city.getName());

        //On redirige sur la page des villes
        return "redirect:/cities";
    }



}
