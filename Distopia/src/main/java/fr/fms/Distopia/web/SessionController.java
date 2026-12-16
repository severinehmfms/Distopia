package fr.fms.Distopia.web;

import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.entities.Movie;
import fr.fms.Distopia.entities.Session;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.MovieService;
import fr.fms.Distopia.services.SessionService;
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
                             //Pour savoir de quelle page on vient
                             @RequestParam(name="retour", defaultValue="")String retour,

                             //Si on vient de la page cinemas
                             @RequestParam(name="page", defaultValue="0")int page,
                             @RequestParam(name="keyword", defaultValue="")String keyword,
                             @RequestParam(name="cityChoice", defaultValue="0")int cityChoice,

                             //Si on vient de la page films
                             @RequestParam(name="pageMovies", defaultValue="0")int pageMovies,
                             @RequestParam(name="cinemaChoice", defaultValue="0")int cinemaChoice,

                             @RequestParam(name="idCinema", defaultValue="0", required=false) Long idCinema,  //Id du cinéma envoyé par le lien
                             @RequestParam(name="idMovie", defaultValue="0", required=false) Long idMovie,  //Id du cinéma envoyé par le lien

                             RedirectAttributes redirectAttributes
    ){
        Cinema cinema;
        Movie movie;
        String error = "";

        Session session = new Session();

        if (idCinema != 0) {
            //On récupère le cinéma par son id si l'id est présent (si on ajoute une séance pour un cinéma donné de base)
            Optional<Cinema> cinemaOptional = cinemaService.getCinemaById(idCinema);
            if (cinemaOptional.isPresent()) {
                cinema = cinemaOptional.get();

                session.setCinema(cinema);

                //On envoie au template le cinéma sélectionné
                model.addAttribute("cinemaselect", cinema);
            }
        }

        if (idMovie != 0) {
            //On récupère le film par son id si l'id est présent (si on ajoute une séance pour un film donné de base)
            Optional<Movie> movieOptional = movieService.getMovieById(idMovie);
            if (movieOptional.isPresent()) {
                movie = movieOptional.get();

                session.setMovie(movie);

                //On envoie au template le film sélectionné
                model.addAttribute("movieSelect", movie);
            }
        }

        //On va récupérer la liste des films pour la liste déroulante
        List<Movie> movies = movieService.getAllMovies();
        //On va récupérer la liste des cinémas pour la liste déroulante
        List<Cinema> lstCinemas = cinemaService.getAllCinemas();

        //On envoie au template la liste des films
        model.addAttribute("listMovies", movies);
        //On envoie au template la liste des films
        model.addAttribute("listCinemas", lstCinemas);

        //On envoie au template la session pour création
        model.addAttribute("session", session);

        //On envoie les informations pour retourner sur la bonne page après
        model.addAttribute("retour", retour);
        //Si on vient de la page des films
        model.addAttribute("pageMovies", pageMovies);
        model.addAttribute("cinemaChoice", cinemaChoice);
        //Si on vient de la page des cinémas
        model.addAttribute("page", page);
        model.addAttribute("cityChoice", cityChoice);
        model.addAttribute("keyword", keyword);

        return "session";
    }

    @PostMapping("/saveSession")
    public String saveSession(@ModelAttribute("session") @Valid Session session, BindingResult bindingResult,

                             @RequestParam(name="retour", defaultValue="")String retour,

                             @RequestParam(name="page", defaultValue="0")int page,
                             @RequestParam(name="keyword", defaultValue="")String keyword,
                             @RequestParam(name="cityChoice", defaultValue="0")int cityChoice,

                             @RequestParam(name="pageMovies", defaultValue="0")int pageMovies,
                             @RequestParam(name="cinemaChoice", defaultValue="0")int cinemaChoice,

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

            //On va récupérer la liste des cinémas pour la liste déroulante
            List<Cinema> lstCinemas = cinemaService.getAllCinemas();
            //On envoie au template la liste des cinémas
            model.addAttribute("listCinemas", lstCinemas);

            // On récupère le cinéma concerné aussi
            if (cinemaId != 0) {
                Cinema cinema = cinemaService.getCinemaById(cinemaId).orElseThrow();
                model.addAttribute("cinemaselect", cinema);
            }

            // Informations de pagination et de recherche (mot clé et la ville sélectionnés pour la recherche)
            model.addAttribute("retour", retour);

            model.addAttribute("page", page);
            model.addAttribute("keyword", keyword);
            model.addAttribute("cityChoice", cityChoice);

            model.addAttribute("pageMovies", pageMovies);
            model.addAttribute("cinemaChoice", cinemaChoice);

            //Si on a au moins une erreur on retourne sur le formulaire
            return "session";
        }

        //On enregistre la session (création ou modification)
        sessionService.save(session);

        //On renvoie les informations pour la page
        redirectAttributes.addAttribute("retour",retour);

        redirectAttributes.addAttribute("page",page);
        redirectAttributes.addAttribute("keyword", keyword);
        redirectAttributes.addAttribute("cityChoice", cityChoice);

        redirectAttributes.addAttribute("pageMovies", pageMovies);
        redirectAttributes.addAttribute("cinemaChoice", cinemaChoice);

        //Si on vient de la page des films on retourne à cette page
        if (retour.equals("movies")){
            return "redirect:/movies";
        }

        //Sinon on redirige sur la page des cinémas
        return "redirect:/index";
    }

    @PostMapping("/sessions")
    public String sessions(Model model,
                        //Si on vient de la page cinemas
                        @RequestParam(name="page", defaultValue="0")int page,
                        @RequestParam(name="keyword", defaultValue="")String keyword,
                        @RequestParam(name="cityChoice", defaultValue="0")int cityChoice,

                        //Si on vient de la page films
                        @RequestParam(name="pageMovies", defaultValue="0")int pageMovies,

                        @RequestParam(name="idCinema", required=false, defaultValue="0")Long idCinema,
                        @RequestParam(name="idMovie", required=false, defaultValue="0")Long idMovie
    ){

       //On va récupérer la liste des séances associées à l'id du cinéma, et/ou l'id du film
        List<Session> sessions = sessionService.getSessionsByCinemaAndMovie(idCinema, idMovie);
        //Page<Session> seances = sessionService.searchSessions(idCinema, idMovie);

        //On envoie au template la liste des cinémas
        model.addAttribute("listSessions", sessions);

        //On envoie au template les informations de recherche pour retourner sur la bonne page tout le temps
        //Si on vient de la page films
        model.addAttribute("pageMovies", pageMovies);
        //Si on vient de la page cinemas
        model.addAttribute("page", page);
        model.addAttribute("keyword", keyword);
        model.addAttribute("cityChoice", cityChoice);

        return "sessions"; //On renvoit sur le template sessions.html
    }



}
