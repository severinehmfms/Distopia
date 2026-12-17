package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.Cinema;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Classe qui fait la communication avec la base de données, pour les cinémas
 */
public interface CinemaRepository extends JpaRepository<Cinema, Long> {

    /**
     * Fonction qui récupère un cinéma par son id
     * @param id
     * @return Cinema
     */
    public Cinema findById(long id);

    /**
     * On récupère la liste de tous les cinémas, sans pagination
     * @return List<Cinema>
     */
    public List<Cinema> findAll();

    /**
     * On recherche la liste des cinémas pour une ville donnée
     * @param id
     * @return List<Cinema>
     */
    public List<Cinema> findByCity_Id(Long id);

     /**
     * On récupère la liste de tous les articles, en gérant la pagination
     * @param pageable the pageable to request a paged result, can be {@link Pageable#unpaged()}, must not be
     *          {@literal null}.
     * @return
     */
    public Page<Cinema> findAll(Pageable pageable);

    /**
     * Méthode qui récupère la liste des cinémas, avec une recherche de mot clé pour le nom
     * @param keyword
     * @param pageable
     * @return
     */
    Page<Cinema> findByNameContains(String keyword, Pageable pageable);

    /**
     * Méthode qui récupère la liste des cinémas, avec la recherche par mot clé ET la recherche par l'id de la ville
     * @param keyword
     * @param id
     * @param pageable
     * @return
     */
    Page<Cinema> findByNameContainsAndCity_Id(String keyword, Long id, Pageable pageable);

}
