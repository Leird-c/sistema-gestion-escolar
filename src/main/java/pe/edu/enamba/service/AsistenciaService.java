package pe.edu.enamba.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.enamba.model.Asistencia;
import pe.edu.enamba.model.Estudiante;
import pe.edu.enamba.repository.AsistenciaRepository;
import pe.edu.enamba.repository.EstudianteRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class AsistenciaService {

    @Autowired
    private AsistenciaRepository asistenciaRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    public List<Asistencia> listarTodas() {
        return asistenciaRepository.findAll();
    }

    public List<Asistencia> listarPorEstudiante(Long estudianteId) {
        return asistenciaRepository.findByEstudianteId(estudianteId);
    }

    public List<Asistencia> listarPorGrupoYFecha(Long grupoId, LocalDate fecha) {
        return asistenciaRepository.findByEstudianteGrupoIdAndFecha(grupoId, fecha);
    }

    public Asistencia obtenerPorId(Long id) {
        return asistenciaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro de asistencia no encontrado con ID: " + id));
    }

    public Asistencia guardar(Asistencia asistencia) {
        Estudiante estudiante = estudianteRepository.findById(asistencia.getEstudiante().getId())
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado."));
        asistencia.setEstudiante(estudiante);
        asistencia.setEstado(asistencia.getEstado().toUpperCase());
        return asistenciaRepository.save(asistencia);
    }

    public Asistencia actualizar(Long id, Asistencia datos) {
        Asistencia existente = obtenerPorId(id);
        existente.setFecha(datos.getFecha());
        existente.setEstado(datos.getEstado().toUpperCase());
        existente.setObservacion(datos.getObservacion());
        return asistenciaRepository.save(existente);
    }

    public void eliminar(Long id) {
        obtenerPorId(id);
        asistenciaRepository.deleteById(id);
    }
    public List<Asistencia> guardarLote(List<Asistencia> asistencias) {
        return asistenciaRepository.saveAll(asistencias);
    }
}