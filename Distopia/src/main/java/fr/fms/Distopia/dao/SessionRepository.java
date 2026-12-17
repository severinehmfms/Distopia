package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.Session;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Classe qui fait la communication avec la base de données, pour les séances
 */
public interface SessionRepository  extends JpaRepository<Session, Long> {

    /**
     * Fonction qui retourne une session par son id
     * @param id
     * @return
     */
    Session findById(double id);

    /**
     * Fonction qui retourne la liste de toutes les sessions
     * @return
     */
    List<Session> findAll();

    /**
     * Fonction qui retourne la liste des sessions pour un cinéma (ex findByCategory_Id)
     * @param idCinema
     * @return
     */
    List<Session> findAllByCinema_Id(Long idCinema);

    /**
     * Fonction qui retourne la liste des sessions pour un film
     * @param idMovie
     * @return
     */
    List<Session> findAllByMovie_Id(Long idMovie);

    /**
     * Fonction qui retourne la liste des sessions pour un cinéma ET un film précis
     * @param idCinema
     * @param idMovie
     * @return
     */
    List<Session> findAllByCinema_IdAndMovie_Id(Long idCinema, Long idMovie);
}
