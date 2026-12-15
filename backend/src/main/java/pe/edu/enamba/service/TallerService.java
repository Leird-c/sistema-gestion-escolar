package pe.edu.enamba.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.enamba.model.Taller;
import pe.edu.enamba.model.Usuario;
import pe.edu.enamba.repository.TallerRepository;
import pe.edu.enamba.repository.UsuarioRepository;

import java.util.List;

@Service
public class TallerService {

    @Autowired
    private TallerRepository tallerRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Taller> listarTodos() {
        return tallerRepository.findAll();
    }

    public Taller obtenerPorId(Long id) {
        return tallerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Taller no encontrado con ID: " + id));
    }

    public Taller guardar(Taller taller) {
        if (taller.getDocente() != null && taller.getDocente().getId() != null) {
            Usuario docente = usuarioRepository.findById(taller.getDocente().getId())
                    .orElseThrow(() -> new RuntimeException("Docente instructor no encontrado."));
            taller.setDocente(docente);
        }
        return tallerRepository.save(taller);
    }

    public Taller actualizar(Long id, Taller datos) {
        Taller existente = obtenerPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setHorario(datos.getHorario());
        existente.setCupos(datos.getCupos());
        if (datos.getDocente() != null && datos.getDocente().getId() != null) {
            Usuario docente = usuarioRepository.findById(datos.getDocente().getId())
                    .orElseThrow(() -> new RuntimeException("Docente instructor no encontrado."));
            existente.setDocente(docente);
        }
        return tallerRepository.save(existente);
    }

    public void eliminar(Long id) {
        obtenerPorId(id);
        tallerRepository.deleteById(id);
    }
}