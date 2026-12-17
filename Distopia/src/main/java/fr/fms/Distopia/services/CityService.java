package fr.fms.Distopia.services;

import fr.fms.Distopia.dao.CityRepository;
import fr.fms.Distopia.entities.City;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Classe de services pour les villes
 */
@Service
public class CityService {
    private final CityRepository cityRepository;

    /**
     * Constructeur avec injection des dépendances
     * @param cityRepository
     */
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

    /**
     * Fonction qui va retourner la liste des villes, en gérant la pagination
     * @param page
     * @param size
     * @return Page<City>
     */
    public Page<City> getCitiesByPage(int page, int size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id")
        );
        return cityRepository.findAllByOrderByNameAsc(pageable);
    }

    /**
     * Fonction pour la suppression d'une ville
     * @param id
     */
    public void deleteCity(Long id) {
        cityRepository.deleteById(id);
    }

    /**
     * Fonction pour sauvegarder une ville
     * @param city
     */
    public void saveCity(City city) {
        cityRepository.save(city);
    }

}

