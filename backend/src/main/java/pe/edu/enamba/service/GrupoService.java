package pe.edu.enamba.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.enamba.model.Grupo;
import pe.edu.enamba.repository.DocenteMateriaRepository;
import pe.edu.enamba.repository.EstudianteRepository;
import pe.edu.enamba.repository.GrupoRepository;

import java.util.List;

@Service
public class GrupoService {

    @Autowired
    private GrupoRepository grupoRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private DocenteMateriaRepository docenteMateriaRepository;

    public List<Grupo> listarTodos() {
        return grupoRepository.findAll();
    }

    public Grupo obtenerPorId(Long id) {
        return grupoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grupo no encontrado con ID: " + id));
    }

    public Grupo guardar(Grupo grupo) {
        return grupoRepository.save(grupo);
    }

    public Grupo actualizar(Long id, Grupo datos) {
        Grupo existente = obtenerPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setNivel(datos.getNivel());
        existente.setAnioLectivo(datos.getAnioLectivo());
        return grupoRepository.save(existente);
    }

    public void eliminar(Long id) {
        obtenerPorId(id);
        if (estudianteRepository.existsByGrupoId(id)) {
            throw new IllegalArgumentException("No se puede eliminar el grupo porque tiene estudiantes matriculados.");
        }
        if (docenteMateriaRepository.existsByGrupoId(id)) {
            throw new IllegalArgumentException("No se puede eliminar el grupo porque tiene materias asignadas.");
        }
        grupoRepository.deleteById(id);
    }
}