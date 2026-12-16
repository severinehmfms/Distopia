package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.City;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository  extends JpaRepository<City, Long> {

    //Fonction qui retourne une ville par son id
    City findById(double id);

    //Fonction qui retourne la liste des villes triées par id asc
    List<City> findAllByOrderByIdAsc();

    //Fonction qui retourne la liste des villes triées par nom asc
    List<City> findAllByOrderByNameAsc();

    //Méthode qui récupère la liste des villes, en gérant la pagination si besoin
    Page<City> findAllByOrderByNameAsc(Pageable pageable);
}
