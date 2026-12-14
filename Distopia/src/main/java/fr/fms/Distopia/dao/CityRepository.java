package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository  extends JpaRepository<City, Long> {

}
