package fr.fms.Distopia.services;

import fr.fms.Distopia.dao.SessionRepository;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.entities.Session;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionService {
    private final SessionRepository sessionRepository;

    public SessionService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    /**
     * Fonction pour sauvegarder une session
     * @param session
     */
    public void save(Session session) {
        sessionRepository.save(session);
    }

    /**
     * Fonction pour la suppression d'une session
     * @param id
     */
    public void deleteSession(Long id) {
        sessionRepository.deleteById(id);
    }

    /**
     * Fonction qui retourne la liste des sessions pour un cinéma et un film
     * @param idCinema
     * @param idMovie
     * @return
     */
    public List<Session> getSessionsByCinemaAndMovie(Long idCinema, Long idMovie) {
        System.out.println("On récupère les sessions pour le cinéma n° "+idCinema+ " et le film n° "+idMovie);
        if (idCinema == 0 && idMovie == 0){
            return sessionRepository.findAll();
        }else if (idCinema == 0){
            return sessionRepository.findAllByMovie_Id(idMovie);
        }else if (idMovie == 0){
            System.out.println("On récupère les sessions pour le cinéma n° "+idCinema);

            return sessionRepository.findAllByCinema_Id(idCinema);
        }else {
            return sessionRepository.findAllByCinema_IdAndMovie_Id(idCinema, idMovie);
        }
    }

}
