package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.Cinema;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {

    //On définit la fonction de récupération d'un cinéma par son id
    public Cinema findById(double id);

    //On récupère la liste de tous les cinémas, sans pagination
    public List<Cinema> findAll();

    //On récupère la liste de tous les articles, en gérant la pagination
    public Page<Cinema> findAll(Pageable pageable);

}
