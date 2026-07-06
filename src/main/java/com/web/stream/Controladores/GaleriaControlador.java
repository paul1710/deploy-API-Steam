package com.web.stream.Controladores;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.web.stream.Objetos.Galeria;
import com.web.stream.Servicio.GaleriaServicio;

@RestController
@RequestMapping("/api/galeria")
@CrossOrigin(origins = "*")
public class GaleriaControlador {

    @Autowired
    private GaleriaServicio galeriaServicio;

    @PostMapping
    public ResponseEntity<Galeria> crear(@RequestBody Galeria galeria) {
        Galeria nuevoElemento = galeriaServicio.crearElemento(galeria);
        return ResponseEntity.ok(nuevoElemento);
    }

    @GetMapping
    public ResponseEntity<List<Galeria>> listar() {
        return ResponseEntity.ok(galeriaServicio.obtenerTodos());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        galeriaServicio.eliminarElemento(id);
        return ResponseEntity.noContent().build();
    }
}