package fr.fms.Distopia.services;

import fr.fms.Distopia.dao.MovieRepository;
import fr.fms.Distopia.entities.Movie;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    /**
     * Fonction qui retourne un film à partir de son id
     * @param id
     * @return Optional<Movie>
     */
    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }

    /**
     * Fonction qui retourne la liste de toutes les films
     * @return List<Movie>
     */
    public List<Movie> getAllMovies() {
        return movieRepository.findAllByOrderByIdAsc();
    }

}
