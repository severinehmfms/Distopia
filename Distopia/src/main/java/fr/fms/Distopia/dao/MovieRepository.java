package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.entities.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    //Fonction qui retourne un film par son id
    Movie findById(double id);

    //Fonction qui retourne la liste des films triée par id asc
    List<Movie> findAllByOrderByIdAsc();

    //Fonction qui retourne la liste des films triée par nom asc
    List<Movie> findAllByOrderByNameAsc();

}
