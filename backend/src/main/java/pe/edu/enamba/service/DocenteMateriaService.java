package pe.edu.enamba.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.enamba.model.DocenteMateria;
import pe.edu.enamba.model.Grupo;
import pe.edu.enamba.model.Materia;
import pe.edu.enamba.model.Usuario;
import pe.edu.enamba.repository.DocenteMateriaRepository;
import pe.edu.enamba.repository.GrupoRepository;
import pe.edu.enamba.repository.MateriaRepository;
import pe.edu.enamba.repository.UsuarioRepository;

import java.util.List;

@Service
public class DocenteMateriaService {

    @Autowired
    private DocenteMateriaRepository docenteMateriaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private MateriaRepository materiaRepository;

    @Autowired
    private GrupoRepository grupoRepository;

    public List<DocenteMateria> listarTodos() {
        return docenteMateriaRepository.findAll();
    }

    public List<DocenteMateria> listarPorDocente(Long docenteId) {
        return docenteMateriaRepository.findByDocenteId(docenteId);
    }

    public DocenteMateria obtenerPorId(Long id) {
        return docenteMateriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asignación docente-materia no encontrada con ID: " + id));
    }

    public DocenteMateria guardar(DocenteMateria asignacion) {
        Usuario docente = usuarioRepository.findById(asignacion.getDocente().getId())
                .orElseThrow(() -> new RuntimeException("Docente no encontrado."));
        Materia materia = materiaRepository.findById(asignacion.getMateria().getId())
                .orElseThrow(() -> new RuntimeException("Materia no encontrada."));
        Grupo grupo = grupoRepository.findById(asignacion.getGrupo().getId())
                .orElseThrow(() -> new RuntimeException("Grupo no encontrado."));

        asignacion.setDocente(docente);
        asignacion.setMateria(materia);
        asignacion.setGrupo(grupo);
        return docenteMateriaRepository.save(asignacion);
    }

    public void eliminar(Long id) {
        obtenerPorId(id);
        docenteMateriaRepository.deleteById(id);
    }
}