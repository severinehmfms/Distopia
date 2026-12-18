package fr.fms.Distopia.web;

import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.entities.Movie;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.CityService;
import fr.fms.Distopia.services.MovieService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Classe controleur pour les films
 */
@Controller
public class MovieController {
    private final MovieService movieService;
    private final CinemaService cinemaService;

    /**
     * Constructeur avec injection des dépendances
     * @param movieService
     * @param cinemaService
     */
    public MovieController(MovieService movieService, CinemaService cinemaService) {
        this.movieService = movieService;
        this.cinemaService = cinemaService;
    }

    //@GetMapping("/movies")
    @RequestMapping(value = "/movies",
            method = {RequestMethod.GET, RequestMethod.POST})
    public String showMovies(Model model,
                             @RequestParam(name="pageMovies", defaultValue="1")int pageMovies,
                             @RequestParam(name="cinemaChoice", defaultValue="0")Long cinemaChoice
    ){

        //On va récupérer la liste des cinémas pour la liste déroulante
        List<Cinema> cinemas = cinemaService.getAllCinemas();

        //On va récupérer la liste des films pour le cinéma choisi
        if (pageMovies==0) pageMovies = 1;
        Page<Movie> movies = movieService.getMoviesByCinema(pageMovies-1, 5, cinemaChoice);

        //On envoie au template la liste des cinémas pour la liste déroulante
        model.addAttribute("listCinemas", cinemas);

        //On envoie au template la liste des films
        model.addAttribute("listMovies", movies);

        //On envoie au template les paramètres de la recherche
        model.addAttribute("cinemaChoice", cinemaChoice);

        return "movies"; //On renvoit sur le template movies.html
    }
}
