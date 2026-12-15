package pe.edu.enamba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.enamba.model.DocenteMateria;

import java.util.List;

@Repository
public interface DocenteMateriaRepository extends JpaRepository<DocenteMateria, Long> {
    boolean existsByMateriaId(Long materiaId);
    boolean existsByGrupoId(Long grupoId);
    List<DocenteMateria> findByDocenteId(Long docenteId);
}
