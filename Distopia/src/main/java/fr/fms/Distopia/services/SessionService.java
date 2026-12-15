package fr.fms.Distopia.services;

import fr.fms.Distopia.dao.SessionRepository;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.entities.Session;
import org.springframework.stereotype.Service;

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
}
