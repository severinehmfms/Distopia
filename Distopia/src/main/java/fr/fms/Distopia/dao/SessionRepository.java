package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.Movie;
import fr.fms.Distopia.entities.Session;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SessionRepository  extends JpaRepository<Session, Long> {

    //Fonction qui retourne une session par son id
    Session findById(double id);

    //Fonction qui retourne la liste de toutes les sessions
    List<Session> findAll();

    //Fonction qui retourne la liste des sessions pour un cinéma (ex findByCategory_Id)
    List<Session> findAllByCinema_Id(Long idCinema);

    //Fonction qui retourne la liste des sessions pour un film
    List<Session> findAllByMovie_Id(Long idMovie);

    //Fonction qui retourne la liste des sessions pour un cinéma ET un film précis
    List<Session> findAllByCinema_IdAndMovie_Id(Long idCinema, Long idMovie);
}
