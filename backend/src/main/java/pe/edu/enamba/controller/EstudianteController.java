package pe.edu.enamba.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.enamba.model.Estudiante;
import pe.edu.enamba.service.EstudianteService;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping
    public List<Estudiante> listarEstudiantes() {
        return estudianteService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerEstudiante(@PathVariable Long id) {
        return new ResponseEntity<>(estudianteService.obtenerPorId(id), HttpStatus.OK);
    }

    @GetMapping("/grupo/{grupoId}")
    public List<Estudiante> listarPorGrupo(@PathVariable Long grupoId) {
        return estudianteService.listarPorGrupo(grupoId);
    }

    @GetMapping("/padre/{padreId}")
    public List<Estudiante> listarPorPadre(@PathVariable Long padreId) {
        return estudianteService.listarPorPadre(padreId);
    }

    @PostMapping
    public ResponseEntity<Estudiante> crearEstudiante(@RequestBody Estudiante estudiante) {
        Estudiante nuevo = estudianteService.guardar(estudiante);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizarEstudiante(@PathVariable Long id, @RequestBody Estudiante estudiante) {
        Estudiante actualizado = estudianteService.actualizar(id, estudiante);
        return new ResponseEntity<>(actualizado, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarEstudiante(@PathVariable Long id) {
        estudianteService.eliminar(id);
        return new ResponseEntity<>("Estudiante eliminado exitosamente", HttpStatus.OK);
    }
}