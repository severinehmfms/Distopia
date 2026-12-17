package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.City;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Classe qui fait la communication avec la base de données, pour les villes
 */
public interface CityRepository  extends JpaRepository<City, Long> {

    /**
     * Fonction qui retourne une ville par son id
     * @param id
     * @return City
     */
    City findById(double id);

    /**
     * Fonction qui retourne la liste des villes triées par id asc
     * @return List<City>
     */
    List<City> findAllByOrderByIdAsc();

    /**
     * Fonction qui retourne la liste des villes triées par nom asc
     * @return List<City>
     */
    List<City> findAllByOrderByNameAsc();

    /**
     * Méthode qui récupère la liste des villes, en gérant la pagination si besoin
     * @param pageable
     * @return Page<City>
     */
    Page<City> findAllByOrderByNameAsc(Pageable pageable);
}
