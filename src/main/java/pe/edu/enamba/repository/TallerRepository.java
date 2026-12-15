package pe.edu.enamba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.enamba.model.Taller;

@Repository
public interface TallerRepository extends JpaRepository<Taller, Long> {
}