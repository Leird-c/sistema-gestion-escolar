package pe.edu.enamba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.enamba.model.Grupo;

@Repository
public interface GrupoRepository extends JpaRepository<Grupo, Long> {
}