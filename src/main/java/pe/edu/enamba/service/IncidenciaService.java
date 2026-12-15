package pe.edu.enamba.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.enamba.model.Estudiante;
import pe.edu.enamba.model.Incidencia;
import pe.edu.enamba.model.Usuario;
import pe.edu.enamba.repository.EstudianteRepository;
import pe.edu.enamba.repository.IncidenciaRepository;
import pe.edu.enamba.repository.UsuarioRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class IncidenciaService {

    @Autowired
    private IncidenciaRepository incidenciaRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Incidencia> listarTodas() {
        return incidenciaRepository.findAll();
    }

    public List<Incidencia> listarPorEstudiante(Long estudianteId) {
        return incidenciaRepository.findByEstudianteId(estudianteId);
    }

    public Incidencia obtenerPorId(Long id) {
        return incidenciaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incidencia no encontrada con ID: " + id));
    }

    public Incidencia guardar(Incidencia incidencia) {
        Estudiante estudiante = estudianteRepository.findById(incidencia.getEstudiante().getId())
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado."));
        incidencia.setEstudiante(estudiante);

        if (incidencia.getDocente() != null && incidencia.getDocente().getId() != null) {
            Usuario docente = usuarioRepository.findById(incidencia.getDocente().getId())
                    .orElseThrow(() -> new RuntimeException("Docente no encontrado."));
            incidencia.setDocente(docente);
        }

        if (incidencia.getFecha() == null) {
            incidencia.setFecha(LocalDate.now());
        }
        incidencia.setTipo(incidencia.getTipo().toUpperCase());
        return incidenciaRepository.save(incidencia);
    }

    public void eliminar(Long id) {
        obtenerPorId(id);
        incidenciaRepository.deleteById(id);
    }
}