package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Classe qui fait la communication avec la base de données, pour les films
 */
public interface MovieRepository extends JpaRepository<Movie, Long> {
    /**
     * Fonction qui retourne un film par son id
     * @param id
     * @return
     */
    Movie findById(double id);

    /**
     * Fonction qui retourne la liste des films triée par id asc
     * @return
     */
    List<Movie> findAllByOrderByIdAsc();

    /**
     * Fonction qui retourne la liste des films triée par nom asc
     * @return
     */
    List<Movie> findAllByOrderByNameAsc();

    /**
     * Méthode qui récupère la liste des films, en gérant la pagination si besoin
     * @param pageable
     * @return
     */
    Page<Movie> findAllByOrderByNameAsc(Pageable pageable);

    /**
     * Méthode qui récupère la liste des films, en gérant la pagination si besoin
     * @param pageable
     * @return
     */
    Page<Movie> findByOrderByNameAsc(Pageable pageable);

    /**
     * Recherche spécifique la liste des films, pour un cinéma - Au format JPQL
     * @param pageable
     * @param idCinema
     * @return
     */
    @Query("SELECT DISTINCT s.movie FROM Session s WHERE s.cinema.id = :idCinema")
    Page<Movie> searchAllMoviesByCinema(Pageable pageable, @Param("idCinema") Long idCinema);

}
