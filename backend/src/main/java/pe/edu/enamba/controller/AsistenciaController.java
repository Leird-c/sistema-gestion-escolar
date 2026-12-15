package pe.edu.enamba.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.enamba.model.Asistencia;
import pe.edu.enamba.service.AsistenciaService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/asistencias")
public class AsistenciaController {

    @Autowired
    private AsistenciaService asistenciaService;

    @GetMapping
    public List<Asistencia> listarAsistencias() {
        return asistenciaService.listarTodas();
    }

    @GetMapping("/estudiante/{estudianteId}")
    public List<Asistencia> listarPorEstudiante(@PathVariable Long estudianteId) {
        return asistenciaService.listarPorEstudiante(estudianteId);
    }

    @GetMapping("/grupo/{grupoId}/fecha/{fecha}")
    public List<Asistencia> listarPorGrupoYFecha(
            @PathVariable Long grupoId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return asistenciaService.listarPorGrupoYFecha(grupoId, fecha);
    }

    @PostMapping
    public ResponseEntity<Asistencia> registrarAsistencia(@RequestBody Asistencia asistencia) {
        Asistencia nueva = asistenciaService.guardar(asistencia);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Asistencia> actualizarAsistencia(@PathVariable Long id,
                                                           @RequestBody Asistencia asistencia) {
        Asistencia actualizada = asistenciaService.actualizar(id, asistencia);
        return new ResponseEntity<>(actualizada, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarAsistencia(@PathVariable Long id) {
        asistenciaService.eliminar(id);
        return new ResponseEntity<>("Asistencia eliminada exitosamente", HttpStatus.OK);
    }
    @PostMapping("/lote")
    public ResponseEntity<List<Asistencia>> registrarLote(@RequestBody List<Asistencia> asistencias) {
        return new ResponseEntity<>(asistenciaService.guardarLote(asistencias), HttpStatus.CREATED);
    }
}