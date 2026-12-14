package fr.fms.Distopia.services;

import fr.fms.Distopia.dao.CinemaRepository;
import org.springframework.stereotype.Service;

@Service
public class CinemaService {
    private final CinemaRepository cinemaRepository;

    //Injection des dépendances
    public CinemaService(CinemaRepository cinemaRepository) {
        this.cinemaRepository = cinemaRepository;
    }


}
