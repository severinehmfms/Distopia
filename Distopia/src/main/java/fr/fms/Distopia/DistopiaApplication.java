package fr.fms.Distopia;

import fr.fms.Distopia.dao.CinemaRepository;
import fr.fms.Distopia.dao.CityRepository;
import fr.fms.Distopia.dao.MovieRepository;
import fr.fms.Distopia.dao.SessionRepository;
import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.entities.Movie;
import fr.fms.Distopia.entities.Session;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@SpringBootApplication
public class DistopiaApplication  implements CommandLineRunner {

	private final CinemaRepository cinemaRepository;
	private final CityRepository cityRepository;
	private final MovieRepository movieRepository;
	private final SessionRepository sessionRepository;

	//Injection des dépendances
    public DistopiaApplication(CinemaRepository cinemaRepository, CityRepository cityRepository, MovieRepository movieRepository, SessionRepository sessionRepository) {
        this.cinemaRepository = cinemaRepository;
        this.cityRepository = cityRepository;
        this.movieRepository = movieRepository;
        this.sessionRepository = sessionRepository;
    }

    public static void main(String[] args) {
		SpringApplication.run(DistopiaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		/*
		//Liste de films en dur
		movieRepository.save(new Movie(null, "Les échos du passé"));
		movieRepository.save(new Movie(null, "Inspector Gadget"));
		movieRepository.save(new Movie(null, "Hamnet"));
		movieRepository.save(new Movie(null, "Le Mage du Kremlin"));
		movieRepository.save(new Movie(null, "Gourou"));
		movieRepository.save(new Movie(null, "Marsupilami"));
		movieRepository.save(new Movie(null, "Jumpers"));
		movieRepository.save(new Movie(null, "Aucun autre choix"));
		movieRepository.save(new Movie(null, "Hurlevent"));
		movieRepository.save(new Movie(null, "La Bataille De Gaulle"));
		movieRepository.save(new Movie(null, "Projet dernière chance"));
		movieRepository.save(new Movie(null, "L’Odyssée"));
		movieRepository.save(new Movie(null, "Les Rayons et les Ombres"));
		movieRepository.save(new Movie(null, "Kill Bill: The Whole Bloody Affair"));
		movieRepository.save(new Movie(null, "Marty Supreme"));
		*/
/*
		//Liste de villes en dur
		City bayonne = new City();
		bayonne.setName("Bayonne");
		cityRepository.save(bayonne);

		City bordeaux = new City();
		bordeaux.setName("Bordeaux");
		cityRepository.save(bordeaux);

		City toulouse = new City();
		toulouse.setName("Toulouse");
		cityRepository.save(toulouse);

		//Liste de cinémas en dur
		cinemaRepository.save(new Cinema(null, "Cinéma prestige", "", bayonne));
		cinemaRepository.save(new Cinema(null, "Cinéma des lutins", "", toulouse));
*/
		/*
		City paris = new City();
		paris.setName("Paris");
		cityRepository.save(paris);
		cinemaRepository.save(new Cinema(null, "Cinéma prestige", "", paris));
		cinemaRepository.save(new Cinema(null, "Cinéma des lumières", "", paris));
		cinemaRepository.save(new Cinema(null, "Cinéma des étoiles", "", paris));
		cinemaRepository.save(new Cinema(null, "Cinéma filant", "", paris));
		cinemaRepository.save(new Cinema(null, "Ciné des petits lapins", "", paris));
		cinemaRepository.save(new Cinema(null, "Cinéma astéroïdal", "", paris));
		cinemaRepository.save(new Cinema(null, "Cinéma merveilleux", "", paris));
		cinemaRepository.save(new Cinema(null, "Cinéma prestigieux", "", paris));
		cinemaRepository.save(new Cinema(null, "Cinéma extraordinaire", "", paris));
		cinemaRepository.save(new Cinema(null, "Cinéma incroyable", "", paris));
		cinemaRepository.save(new Cinema(null, "Cinéma prodigieux", "", paris));
		cinemaRepository.save(new Cinema(null, "Cinéma époustouflant", "", paris));
		*/

		/*Cinema cinema = cinemaRepository.findById(10);
        List<Movie> lstMovies = movieRepository.findAllByOrderByNameAsc();
		for (Movie movie : lstMovies) {
			Session session = new Session();
			session.setDate(LocalDate.now());
			session.setStartTime(LocalTime.now());
			session.setMovie(movie);
			session.setCinema(cinema);
			sessionRepository.save(session);
		}*/

	}
}
