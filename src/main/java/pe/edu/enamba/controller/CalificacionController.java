package pe.edu.enamba.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.enamba.model.Calificacion;
import pe.edu.enamba.service.CalificacionService;

import java.util.List;

@RestController
@RequestMapping("/api/calificaciones")
public class CalificacionController {

    @Autowired
    private CalificacionService calificacionService;

    @GetMapping
    public List<Calificacion> listarCalificaciones() {
        return calificacionService.listarTodas();
    }

    @GetMapping("/estudiante/{estudianteId}")
    public List<Calificacion> listarPorEstudiante(@PathVariable Long estudianteId) {
        return calificacionService.listarPorEstudiante(estudianteId);
    }

    @GetMapping("/estudiante/{estudianteId}/bimestre/{bimestre}")
    public List<Calificacion> listarPorEstudianteYBimestre(@PathVariable Long estudianteId,
                                                           @PathVariable Integer bimestre) {
        return calificacionService.listarPorEstudianteYBimestre(estudianteId, bimestre);
    }

    @PostMapping
    public ResponseEntity<Calificacion> registrarCalificacion(@RequestBody Calificacion calificacion) {
        Calificacion nueva = calificacionService.guardar(calificacion);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Calificacion> actualizarCalificacion(@PathVariable Long id,
                                                               @RequestBody Calificacion calificacion) {
        Calificacion actualizada = calificacionService.actualizar(id, calificacion);
        return new ResponseEntity<>(actualizada, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarCalificacion(@PathVariable Long id) {
        calificacionService.eliminar(id);
        return new ResponseEntity<>("Calificación eliminada exitosamente", HttpStatus.OK);
    }
}