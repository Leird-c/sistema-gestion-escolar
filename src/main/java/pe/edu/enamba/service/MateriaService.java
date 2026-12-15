package pe.edu.enamba.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.enamba.model.Materia;
import pe.edu.enamba.repository.CalificacionRepository;
import pe.edu.enamba.repository.DocenteMateriaRepository;
import pe.edu.enamba.repository.MateriaRepository;

import java.util.List;

@Service
public class MateriaService {

    @Autowired
    private MateriaRepository materiaRepository;

    @Autowired
    private DocenteMateriaRepository docenteMateriaRepository;

    @Autowired
    private CalificacionRepository calificacionRepository;

    public List<Materia> listarTodas() {
        return materiaRepository.findAll();
    }

    public Materia obtenerPorId(Long id) {
        return materiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Materia no encontrada con ID: " + id));
    }

    public Materia guardar(Materia materia) {
        if (materiaRepository.existsByNombre(materia.getNombre())) {
            throw new IllegalArgumentException("Ya existe una materia registrada con ese nombre.");
        }
        return materiaRepository.save(materia);
    }

    public Materia actualizar(Long id, Materia datos) {
        Materia existente = obtenerPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        return materiaRepository.save(existente);
    }

    public void eliminar(Long id) {
        obtenerPorId(id);
        if (docenteMateriaRepository.existsByMateriaId(id) || calificacionRepository.existsByMateriaId(id)) {
            throw new IllegalArgumentException("No se puede eliminar la materia porque tiene asignaciones o calificaciones asociadas.");
        }
        materiaRepository.deleteById(id);
    }
}