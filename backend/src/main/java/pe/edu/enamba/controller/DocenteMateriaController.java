package pe.edu.enamba.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.enamba.model.DocenteMateria;
import pe.edu.enamba.service.DocenteMateriaService;

import java.util.List;

@RestController
@RequestMapping("/api/docente-materias")
public class DocenteMateriaController {

    @Autowired
    private DocenteMateriaService docenteMateriaService;

    @GetMapping
    public List<DocenteMateria> listarAsignaciones() {
        return docenteMateriaService.listarTodos();
    }

    @GetMapping("/docente/{docenteId}")
    public List<DocenteMateria> listarPorDocente(@PathVariable Long docenteId) {
        return docenteMateriaService.listarPorDocente(docenteId);
    }

    @PostMapping
    public ResponseEntity<DocenteMateria> crearAsignacion(@RequestBody DocenteMateria asignacion) {
        DocenteMateria nueva = docenteMateriaService.guardar(asignacion);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarAsignacion(@PathVariable Long id) {
        docenteMateriaService.eliminar(id);
        return new ResponseEntity<>("Asignación eliminada exitosamente", HttpStatus.OK);
    }
}