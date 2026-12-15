package pe.edu.enamba.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.enamba.model.Calificacion;
import pe.edu.enamba.model.Estudiante;
import pe.edu.enamba.model.Materia;
import pe.edu.enamba.repository.CalificacionRepository;
import pe.edu.enamba.repository.EstudianteRepository;
import pe.edu.enamba.repository.MateriaRepository;

import java.util.List;

@Service
public class CalificacionService {

    @Autowired
    private CalificacionRepository calificacionRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private MateriaRepository materiaRepository;

    public List<Calificacion> listarTodas() {
        return calificacionRepository.findAll();
    }

    public List<Calificacion> listarPorEstudiante(Long estudianteId) {
        return calificacionRepository.findByEstudianteId(estudianteId);
    }

    public List<Calificacion> listarPorEstudianteYBimestre(Long estudianteId, Integer bimestre) {
        return calificacionRepository.findByEstudianteIdAndBimestre(estudianteId, bimestre);
    }

    public Calificacion obtenerPorId(Long id) {
        return calificacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Calificación no encontrada con ID: " + id));
    }

    public Calificacion guardar(Calificacion calificacion) {
        if (calificacion.getNota() == null || calificacion.getNota() < 0 || calificacion.getNota() > 20) {
            throw new IllegalArgumentException("La calificación debe estar en el rango vigesimal de 0 a 20.");
        }
        Estudiante estudiante = estudianteRepository.findById(calificacion.getEstudiante().getId())
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado."));
        Materia materia = materiaRepository.findById(calificacion.getMateria().getId())
                .orElseThrow(() -> new RuntimeException("Materia no encontrada."));

        calificacion.setEstudiante(estudiante);
        calificacion.setMateria(materia);
        return calificacionRepository.save(calificacion);
    }

    public Calificacion actualizar(Long id, Calificacion datos) {
        Calificacion existente = obtenerPorId(id);
        if (datos.getNota() == null || datos.getNota() < 0 || datos.getNota() > 20) {
            throw new IllegalArgumentException("La calificación debe estar en el rango vigesimal de 0 a 20.");
        }
        existente.setBimestre(datos.getBimestre());
        existente.setNota(datos.getNota());
        existente.setObservacion(datos.getObservacion());
        return calificacionRepository.save(existente);
    }

    public void eliminar(Long id) {
        obtenerPorId(id);
        calificacionRepository.deleteById(id);
    }
}