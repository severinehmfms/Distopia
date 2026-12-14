package fr.fms.Distopia.services;

import fr.fms.Distopia.dao.CinemaRepository;
import fr.fms.Distopia.dao.CityRepository;
import org.springframework.stereotype.Service;

@Service
public class CityService {
    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }
}
