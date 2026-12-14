package fr.fms.Distopia.services;

import fr.fms.Distopia.dao.CinemaRepository;
import fr.fms.Distopia.dao.CityRepository;
import fr.fms.Distopia.entities.City;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CityService {
    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    /**
     * Fonction qui retourne une ville à partir de son id
     * @param id
     * @return Optional<City>
     */
    public Optional<City> getCityById(Long id) {
        return cityRepository.findById(id);
    }

    /**
     * Fonction qui retourne la liste de toutes les villes
     * @return List<City>
     */
    public List<City> getAllCities() {
        return cityRepository.findAllByOrderByIdAsc();
    }

}
