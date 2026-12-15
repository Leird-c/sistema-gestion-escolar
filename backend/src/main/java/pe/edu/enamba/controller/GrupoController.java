package pe.edu.enamba.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.enamba.model.Grupo;
import pe.edu.enamba.service.GrupoService;

import java.util.List;

@RestController
@RequestMapping("/api/grupos")
public class GrupoController {

    @Autowired
    private GrupoService grupoService;

    @GetMapping
    public List<Grupo> listarGrupos() {
        return grupoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Grupo> obtenerGrupo(@PathVariable Long id) {
        return new ResponseEntity<>(grupoService.obtenerPorId(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Grupo> crearGrupo(@RequestBody Grupo grupo) {
        Grupo nuevo = grupoService.guardar(grupo);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grupo> actualizarGrupo(@PathVariable Long id, @RequestBody Grupo grupo) {
        Grupo actualizado = grupoService.actualizar(id, grupo);
        return new ResponseEntity<>(actualizado, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarGrupo(@PathVariable Long id) {
        grupoService.eliminar(id);
        return new ResponseEntity<>("Grupo eliminado exitosamente", HttpStatus.OK);
    }
}