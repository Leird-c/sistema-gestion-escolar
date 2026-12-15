package pe.edu.enamba.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.enamba.model.Materia;
import pe.edu.enamba.service.MateriaService;

import java.util.List;

@RestController
@RequestMapping("/api/materias")
public class MateriaController {

    @Autowired
    private MateriaService materiaService;

    @GetMapping
    public List<Materia> listarMaterias() {
        return materiaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Materia> obtenerMateria(@PathVariable Long id) {
        return new ResponseEntity<>(materiaService.obtenerPorId(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Materia> crearMateria(@RequestBody Materia materia) {
        Materia nueva = materiaService.guardar(materia);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Materia> actualizarMateria(@PathVariable Long id, @RequestBody Materia materia) {
        Materia actualizada = materiaService.actualizar(id, materia);
        return new ResponseEntity<>(actualizada, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarMateria(@PathVariable Long id) {
        materiaService.eliminar(id);
        return new ResponseEntity<>("Materia eliminada exitosamente", HttpStatus.OK);
    }
}