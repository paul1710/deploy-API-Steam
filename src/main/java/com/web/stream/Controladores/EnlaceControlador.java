package com.web.stream.Controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.web.stream.Objetos.Enlace;
import com.web.stream.Servicio.EnlaceServicio;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/enlaces")
@CrossOrigin(origins = "*")
public class EnlaceControlador {

    @Autowired
    private EnlaceServicio enlaceServicio;

    // Crear un nuevo enlace
    @PostMapping
    public ResponseEntity<Enlace> crearEnlace(
            @Valid @org.springframework.web.bind.annotation.RequestBody Enlace enlace) {

        Enlace nuevoEnlace = enlaceServicio.crearEnlace(enlace);

        return ResponseEntity.ok(nuevoEnlace);
    }

    // Listar todos los enlaces
    @GetMapping
    public ResponseEntity<java.util.List<Enlace>> obtenerTodosLosEnlaces() {
        // OJO: Si el método en EnlaceServicio se llama diferente (ej: listarTodos(),
        // obtenerTodos()),
        // solo cambien el nombre aquí abajo:
        java.util.List<Enlace> enlaces = enlaceServicio.obtenerTodos();

        return ResponseEntity.ok(enlaces);
    }

    // Buscar enlace por ID
    @GetMapping("/{id}")
    public ResponseEntity<Enlace> obtenerEnlacePorId(
            @PathVariable Long id) {

        Enlace enlace = enlaceServicio.obtenerEnlacePorId(id);

        if (enlace == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(enlace);
    }

    // Actualizar enlace
    @PutMapping("/{id}")
    public ResponseEntity<Enlace> actualizarEnlace(
            @PathVariable Long id,
            @Valid @org.springframework.web.bind.annotation.RequestBody Enlace enlaceActualizado) {

        Enlace enlace = enlaceServicio.actualizarEnlace(
                id,
                enlaceActualizado);

        if (enlace == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(enlace);
    }

    // Eliminar enlace
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEnlace(
            @PathVariable Long id) {

        Enlace enlace = enlaceServicio.obtenerEnlacePorId(id);

        if (enlace == null) {
            return ResponseEntity.notFound().build();
        }

        enlaceServicio.eliminarEnlace(id);

        return ResponseEntity.noContent().build();
    }
}