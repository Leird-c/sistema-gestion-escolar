package pe.edu.enamba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.enamba.model.Estudiante;

import java.util.List;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    boolean existsByDni(String dni);
    boolean existsByGrupoId(Long grupoId);
    List<Estudiante> findByGrupoId(Long grupoId);
    List<Estudiante> findByPadreId(Long padreId);
}