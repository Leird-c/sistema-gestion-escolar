package pe.edu.enamba.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.enamba.model.Horario;
import pe.edu.enamba.service.HorarioService;

import java.util.List;

@RestController
@RequestMapping("/api/horarios")
public class HorarioController {

    @Autowired
    private HorarioService horarioService;

    @GetMapping
    public List<Horario> listarHorarios() {
        return horarioService.listarTodos();
    }

    @GetMapping("/grupo/{grupoId}")
    public List<Horario> listarPorGrupo(@PathVariable Long grupoId) {
        return horarioService.listarPorGrupo(grupoId);
    }

    @GetMapping("/docente/{docenteId}")
    public List<Horario> listarPorDocente(@PathVariable Long docenteId) {
        return horarioService.listarPorDocente(docenteId);
    }

    @PostMapping
    public ResponseEntity<Horario> crearHorario(@RequestBody Horario horario) {
        Horario nuevo = horarioService.guardar(horario);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Horario> actualizarHorario(@PathVariable Long id,
                                                     @RequestBody Horario horario) {
        Horario actualizado = horarioService.actualizar(id, horario);
        return new ResponseEntity<>(actualizado, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarHorario(@PathVariable Long id) {
        horarioService.eliminar(id);
        return new ResponseEntity<>("Horario eliminado exitosamente", HttpStatus.OK);
    }
}