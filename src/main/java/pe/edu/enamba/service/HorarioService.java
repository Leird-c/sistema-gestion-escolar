package pe.edu.enamba.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.enamba.model.DocenteMateria;
import pe.edu.enamba.model.Horario;
import pe.edu.enamba.repository.DocenteMateriaRepository;
import pe.edu.enamba.repository.HorarioRepository;

import java.util.List;

@Service
public class HorarioService {

    @Autowired
    private HorarioRepository horarioRepository;

    @Autowired
    private DocenteMateriaRepository docenteMateriaRepository;

    public List<Horario> listarTodos() {
        return horarioRepository.findAll();
    }

    public List<Horario> listarPorGrupo(Long grupoId) {
        return horarioRepository.findByDocenteMateriaGrupoId(grupoId);
    }

    public List<Horario> listarPorDocente(Long docenteId) {
        return horarioRepository.findByDocenteMateriaDocenteId(docenteId);
    }

    public Horario obtenerPorId(Long id) {
        return horarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Horario no encontrado con ID: " + id));
    }

    public Horario guardar(Horario horario) {
        DocenteMateria dm = docenteMateriaRepository.findById(horario.getDocenteMateria().getId())
                .orElseThrow(() -> new RuntimeException("Asignación docente-materia no encontrada."));
        horario.setDocenteMateria(dm);
        horario.setDiaSemana(horario.getDiaSemana().toUpperCase());
        return horarioRepository.save(horario);
    }

    public Horario actualizar(Long id, Horario datos) {
        Horario existente = obtenerPorId(id);
        existente.setDiaSemana(datos.getDiaSemana().toUpperCase());
        existente.setHoraInicio(datos.getHoraInicio());
        existente.setHoraFin(datos.getHoraFin());
        existente.setAula(datos.getAula());
        return horarioRepository.save(existente);
    }

    public void eliminar(Long id) {
        obtenerPorId(id);
        horarioRepository.deleteById(id);
    }
}