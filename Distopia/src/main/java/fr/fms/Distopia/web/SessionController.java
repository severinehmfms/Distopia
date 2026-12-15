package fr.fms.Distopia.web;

import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.entities.Movie;
import fr.fms.Distopia.entities.Session;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.MovieService;
import fr.fms.Distopia.services.SessionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class SessionController {
    private final CinemaService cinemaService;
    private final SessionService sessionService;
    private final MovieService movieService;

    //Injections des dépendances
    public SessionController(CinemaService cinemaService, SessionService sessionService, MovieService movieService) {
        this.cinemaService = cinemaService;
        this.sessionService = sessionService;
        this.movieService = movieService;
    }

    @PostMapping("/session")
    public String addSession(Model model,
                             @RequestParam(name="id", required=false) Long id,
                             @RequestParam(name="page", defaultValue="0")int page,
                             @RequestParam(name="keyword", defaultValue="")String keyword,
                             @RequestParam(name="cityChoice", defaultValue="0")int cityChoice,
                             RedirectAttributes redirectAttributes
    ){
        Cinema cinema;
        String error = "";
        //On récupère le cinéma par son id si l'id est présent (si on ajoute une séance pour un cinéma donné de base)
        Optional<Cinema> cinemaOptional = cinemaService.getCinemaById(id);
        if (cinemaOptional.isPresent()){
            cinema = cinemaOptional.get();

            //On envoie au template le cinéma sélectionné
            model.addAttribute("cinemaselect", cinema);
        }


        //On va récupérer la liste des films pour la liste déroulante
        List<Movie> movies = movieService.getAllMovies();

        //On envoie au template la liste des films
        model.addAttribute("listMovies", movies);

        //On envoie au template la session
        model.addAttribute("session", new Session());

        //On envoie les informations pour retourner sur la bonne page après
        model.addAttribute("page", page);
        model.addAttribute("cityChoice", cityChoice);
        model.addAttribute("keyword", keyword);

        return "session";
    }

    @PostMapping("/saveSession")
    public String saveSession(@ModelAttribute("session") @Valid Session session, BindingResult bindingResult,
                             @RequestParam(name="page", defaultValue="0")int page,
                             @RequestParam(name="keyword", defaultValue="")String keyword,
                             @RequestParam(name="cityChoice", defaultValue="0")int cityChoice,
                             @RequestParam(name="cinemaId", defaultValue="0")long cinemaId,
                             RedirectAttributes redirectAttributes,
                             Model model //On remet le modèle pour en cas d'erreur pouvoir renvoyer des informations...
    ){

        //On vérifie si pas d'erreur dans le formulaire
        if (bindingResult.hasErrors()){
            //ATTENTION Il faut renvoyer aussi la liste des films, et le cinéma choisi quand il y a une erreur sinon on perd la liste déroulante...
            //On va récupérer la liste des films pour la liste déroulante
            List<Movie> movies = movieService.getAllMovies();
            //On envoie au template la liste des films
            model.addAttribute("listMovies", movies);

            // On récupère le cinéma concerné aussi
            Cinema cinema = cinemaService.getCinemaById(cinemaId).orElseThrow();
            model.addAttribute("cinemaselect", cinema);

            // Informations de pagination et de recherche (mot clé et la ville sélectionnés pour la recherche)
            model.addAttribute("page", page);
            model.addAttribute("keyword", keyword);
            model.addAttribute("cityChoice", cityChoice);

            //Si on a au moins une erreur on retourne sur le formulaire
            return "session";
        }

        //On enregistre la session (création ou modification)
        sessionService.save(session);

        //On renvoie les informations pour la page
        redirectAttributes.addAttribute("page",page);
        redirectAttributes.addAttribute("keyword", keyword);
        redirectAttributes.addAttribute("cityChoice", cityChoice);

        //On redirige sur la page index
        return "redirect:/index";
    }



}
