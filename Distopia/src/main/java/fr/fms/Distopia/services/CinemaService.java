package fr.fms.Distopia.services;

import fr.fms.Distopia.dao.CinemaRepository;
import fr.fms.Distopia.entities.Cinema;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Classe de services pour les cinémas
 */
@Service
public class CinemaService {
    private final CinemaRepository cinemaRepository;

    /**
     * Constructeur avec injection des dépendances
     * @param cinemaRepository
     */
    public CinemaService(CinemaRepository cinemaRepository) {
        this.cinemaRepository = cinemaRepository;
    }

    /**
     * Fonction qui va retourner un cinéma à partir de son id
     * @param id
     * @return Optional<Cinema>
     */
    public Optional<Cinema> getCinemaById(Long id) {
        return cinemaRepository.findById(id);
    }

    /**
     * Fonction qui va retourner tous les cinémas d'une ville
     * @param idCity
     * @return
     */
    public List<Cinema> getCinemasByCity(Long idCity) {
        return cinemaRepository.findByCity_Id(idCity);
    }

    /**
     * Fonction qui teste si au moins un cinéma est relié à la ville dont l'id est en paramètre
     * @param idCity
     * @return
     */
    public boolean isExistCinemasByCity(Long idCity){
        List<Cinema> lstResults = getCinemasByCity(idCity);
        if (lstResults.isEmpty()){
            return false;
        }else{
            return true;
        }
    }

    /**
     * Fonction qui va retourner la liste de tous les cinémas
     * @return List<Cinema>
     */
    public List<Cinema> getAllCinemas() {
        return cinemaRepository.findAll();
    }

    /**
     * Fonction qui va retourner la liste des cineméas, en gérant la pagination
     * @param page
     * @param size
     * @return Page<Cinema>
     */
    public Page<Cinema> getCinemasByPage(int page, int size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id")
        );
        return cinemaRepository.findAll(pageable);
    }

    /**
     * Fonction qui va retourner la liste des cinémas par mot clé ET par id de la ville, avec pagination
     */
    public Page<Cinema> searchCinemas(String keyword, int page, int size, int city){
        if (city != 0){
            return cinemaRepository.findByNameContainsAndCity_Id(keyword, (long) city, PageRequest.of(page, size));
        }else{
            return cinemaRepository.findByNameContains(keyword, PageRequest.of(page, size));
        }
    }

    /**
     * Fonction pour supprimer un cinéma
     * @param id
     */
    public void deleteCinema(Long id) {
        cinemaRepository.deleteById(id);
    }

    /**
     * Fonction pour sauvegarder un cinéma
     * @param cinema
     */
    public void saveCinema(Cinema cinema) {
        cinemaRepository.save(cinema);
    }

}
