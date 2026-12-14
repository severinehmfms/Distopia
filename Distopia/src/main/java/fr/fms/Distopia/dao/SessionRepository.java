package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.Session;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository  extends JpaRepository<Session, Long> {

}
