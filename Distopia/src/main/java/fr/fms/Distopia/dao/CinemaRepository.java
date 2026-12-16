package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.Cinema;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {

    //On définit la fonction de récupération d'un cinéma par son id
    public Cinema findById(long id);

    //On récupère la liste de tous les cinémas, sans pagination
    public List<Cinema> findAll();

    //On récupère la liste de tous les cinémas reliés à une ville donnée
    public List<Cinema> findByCity_Id(Long id);

    //On récupère la liste de tous les articles, en gérant la pagination
    public Page<Cinema> findAll(Pageable pageable);

    //Méthode qui récupère la liste des cinémas, avec une recherche de mot clé pour le nom
    Page<Cinema> findByNameContains(String keyword, Pageable pageable);

    //Méthode qui récupère la liste des cinémas, avec la recherche par mot clé ET la recherche par l'id de la ville
    Page<Cinema> findByNameContainsAndCity_Id(String keyword, Long id, Pageable pageable);




}
