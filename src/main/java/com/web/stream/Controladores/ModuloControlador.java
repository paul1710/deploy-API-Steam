package com.web.stream.Controladores;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.web.stream.Objetos.Modulo;
import com.web.stream.Servicio.ModuloServicio;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/modulos")
@CrossOrigin(origins = "*")
public class ModuloControlador {

    @Autowired
    private ModuloServicio moduloServicio;

    // crear un nuevo modulo
    @PostMapping
    public ResponseEntity<Modulo> crearModulo(@Valid @RequestBody Modulo modulo) {
        Modulo nuevoModulo = moduloServicio.crearModulo(modulo);
        return ResponseEntity.ok(nuevoModulo);
    }

    // listar los modulos
    @GetMapping
    public ResponseEntity<List<Modulo>> obtenerModulos() {
        return ResponseEntity.ok(moduloServicio.obtenerModulos());
    }

    // buscar modulo por ID
    @GetMapping("/{id}")
    public ResponseEntity<Modulo> obtenerModuloPorId(@PathVariable Long id) {
        Modulo modulo = moduloServicio.obtenerModuloPorId(id);

        if (modulo == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(modulo);
    }

    // actualizar datos del modulo
    @PutMapping("/{id}")
    public ResponseEntity<Modulo> actualizarModulo(
            @PathVariable Long id,
            @Valid @RequestBody Modulo moduloActualizado) {

        Modulo modulo = moduloServicio.actualizarModulo(id, moduloActualizado);

        if (modulo == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(modulo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarModulo(@PathVariable Long id) {
        Modulo modulo = moduloServicio.obtenerModuloPorId(id);

        if (modulo == null) {
            return ResponseEntity.notFound().build();
        }

        moduloServicio.eliminarModulo(id);
        return ResponseEntity.noContent().build();
    }
}