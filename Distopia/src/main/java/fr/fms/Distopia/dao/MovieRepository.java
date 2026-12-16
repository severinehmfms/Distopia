package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    //Fonction qui retourne un film par son id
    Movie findById(double id);

    //Fonction qui retourne la liste des films triée par id asc
    List<Movie> findAllByOrderByIdAsc();

    //Fonction qui retourne la liste des films triée par nom asc
    List<Movie> findAllByOrderByNameAsc();

    //Méthode qui récupère la liste des films, en gérant la pagination si besoin
    Page<Movie> findAllByOrderByNameAsc(Pageable pageable);

    //Méthode qui récupère la liste des films, en gérant la pagination si besoin
    Page<Movie> findByOrderByNameAsc(Pageable pageable);

    //Recherche spécifique la liste des films, pour un cinéma
    /*//Format natif, mais bug
    @Query(value = "SELECT DISTINCT movie.* FROM movie " +
            "JOIN session ON session.movie_id = movie.id " +
            "JOIN cinema ON session.cinema_id = cinema.id " +
            "WHERE cinema.id = :idCinema",
            nativeQuery = true)*/
    //Format JPQL
    @Query("SELECT DISTINCT s.movie FROM Session s WHERE s.cinema.id = :idCinema")
    //List<Movie> searchAllMoviesByCinema(@Param("idCinema") Long idCinema);
    Page<Movie> searchAllMoviesByCinema(Pageable pageable, @Param("idCinema") Long idCinema);

}
