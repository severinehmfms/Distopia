package fr.fms.Distopia.services;

import fr.fms.Distopia.dao.MovieRepository;
import fr.fms.Distopia.dao.SessionRepository;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    private final MovieRepository movieRepository;
    private final SessionRepository sessionRepository;

    //On injecte les dépendances
    public MovieService(MovieRepository movieRepository, SessionRepository sessionRepository) {
        this.movieRepository = movieRepository;
        this.sessionRepository = sessionRepository;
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

    /**
     * Fonction qui va retourner la liste des films, en gérant la pagination
     * @param page
     * @param size
     * @return Page<Movie>
     */
    public Page<Movie> getMoviesByPage(int page, int size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id")
        );
        return movieRepository.findAllByOrderByNameAsc(pageable);
    }

    /**
     * Fonction qui va retourner la liste des films pour un cinéma
     * @param page
     * @param size
     * @param idCinema
     * @return
     */
    public Page<Movie> getMoviesByCinema(int page, int size, Long idCinema) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id")
        );
        if (idCinema ==0){
            //On récupère la liste des films proposés par un cinéma
            return movieRepository.findAllByOrderByNameAsc(pageable);
        }else {
            //On récupère la liste des films proposés par un cinéma
            return movieRepository.searchAllMoviesByCinema(pageable, idCinema);
        }
    }



}
