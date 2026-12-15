package pe.edu.enamba.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.enamba.model.Estudiante;
import pe.edu.enamba.model.Grupo;
import pe.edu.enamba.model.Usuario;
import pe.edu.enamba.repository.EstudianteRepository;
import pe.edu.enamba.repository.GrupoRepository;
import pe.edu.enamba.repository.UsuarioRepository;

import java.util.List;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private GrupoRepository grupoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Estudiante> listarTodos() {
        return estudianteRepository.findAll();
    }

    public List<Estudiante> listarPorGrupo(Long grupoId) {
        return estudianteRepository.findByGrupoId(grupoId);
    }

    public List<Estudiante> listarPorPadre(Long padreId) {
        return estudianteRepository.findByPadreId(padreId);
    }

    public Estudiante obtenerPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
    }

    public Estudiante guardar(Estudiante estudiante) {
        if (estudiante.getDni() == null || estudiante.getDni().length() != 8) {
            throw new IllegalArgumentException("El DNI del estudiante debe tener exactamente 8 dígitos.");
        }
        if (estudianteRepository.existsByDni(estudiante.getDni())) {
            throw new IllegalArgumentException("Ya existe un estudiante registrado con el DNI: " + estudiante.getDni());
        }
        if (estudiante.getGrupo() == null || estudiante.getGrupo().getId() == null) {
            throw new IllegalArgumentException("Debe asignar un grupo válido al estudiante.");
        }

        Grupo grupo = grupoRepository.findById(estudiante.getGrupo().getId())
                .orElseThrow(() -> new RuntimeException("El grupo asignado no existe."));
        estudiante.setGrupo(grupo);

        if (estudiante.getPadre() != null && estudiante.getPadre().getId() != null) {
            Usuario padre = usuarioRepository.findById(estudiante.getPadre().getId())
                    .orElseThrow(() -> new RuntimeException("El padre/apoderado asignado no existe."));
            estudiante.setPadre(padre);
        } else {
            estudiante.setPadre(null);
        }

        return estudianteRepository.save(estudiante);
    }

    public Estudiante actualizar(Long id, Estudiante datos) {
        Estudiante existente = obtenerPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setDni(datos.getDni());
        existente.setFechaNacimiento(datos.getFechaNacimiento());

        if (datos.getGrupo() != null && datos.getGrupo().getId() != null) {
            Grupo grupo = grupoRepository.findById(datos.getGrupo().getId())
                    .orElseThrow(() -> new RuntimeException("El grupo asignado no existe."));
            existente.setGrupo(grupo);
        }

        if (datos.getPadre() != null && datos.getPadre().getId() != null) {
            Usuario padre = usuarioRepository.findById(datos.getPadre().getId())
                    .orElseThrow(() -> new RuntimeException("El padre/apoderado asignado no existe."));
            existente.setPadre(padre);
        } else {
            existente.setPadre(null);
        }

        return estudianteRepository.save(existente);
    }

    public void eliminar(Long id) {
        obtenerPorId(id);
        estudianteRepository.deleteById(id);
    }
}