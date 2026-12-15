package pe.edu.enamba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.enamba.model.Materia;

@Repository
public interface MateriaRepository extends JpaRepository<Materia, Long> {
    boolean existsByNombre(String nombre);
}