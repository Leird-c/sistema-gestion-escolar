package pe.edu.enamba.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.enamba.model.Incidencia;
import pe.edu.enamba.service.IncidenciaService;

import java.util.List;

@RestController
@RequestMapping("/api/incidencias")
public class IncidenciaController {

    @Autowired
    private IncidenciaService incidenciaService;

    @GetMapping
    public List<Incidencia> listarIncidencias() {
        return incidenciaService.listarTodas();
    }

    @GetMapping("/estudiante/{estudianteId}")
    public List<Incidencia> listarPorEstudiante(@PathVariable Long estudianteId) {
        return incidenciaService.listarPorEstudiante(estudianteId);
    }

    @PostMapping
    public ResponseEntity<Incidencia> registrarIncidencia(@RequestBody Incidencia incidencia) {
        Incidencia nueva = incidenciaService.guardar(incidencia);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarIncidencia(@PathVariable Long id) {
        incidenciaService.eliminar(id);
        return new ResponseEntity<>("Incidencia eliminada exitosamente", HttpStatus.OK);
    }
}