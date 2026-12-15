package pe.edu.enamba.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.enamba.model.Taller;
import pe.edu.enamba.service.TallerService;

import java.util.List;

@RestController
@RequestMapping("/api/talleres")
public class TallerController {

    @Autowired
    private TallerService tallerService;

    @GetMapping
    public List<Taller> listarTalleres() {
        return tallerService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Taller> obtenerTaller(@PathVariable Long id) {
        return new ResponseEntity<>(tallerService.obtenerPorId(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Taller> crearTaller(@RequestBody Taller taller) {
        Taller nuevo = tallerService.guardar(taller);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Taller> actualizarTaller(@PathVariable Long id,
                                                   @RequestBody Taller taller) {
        Taller actualizado = tallerService.actualizar(id, taller);
        return new ResponseEntity<>(actualizado, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarTaller(@PathVariable Long id) {
        tallerService.eliminar(id);
        return new ResponseEntity<>("Taller eliminado exitosamente", HttpStatus.OK);
    }
}