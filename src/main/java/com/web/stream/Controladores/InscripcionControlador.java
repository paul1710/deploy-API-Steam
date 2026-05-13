package com.web.stream.Controladores;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.web.stream.Objetos.Inscripciones;
import com.web.stream.Servicio.InscripcionServicio;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/inscripciones")
@CrossOrigin(origins = "*")
public class InscripcionControlador {

    private final InscripcionServicio inscripcionServicio;

    // Constructor Injection
    public InscripcionControlador(InscripcionServicio inscripcionServicio) {
        this.inscripcionServicio = inscripcionServicio;
    }

    // POST: Crear inscripción
    @PostMapping
    public ResponseEntity<Inscripciones> crearInscripcion(
            @Valid @RequestBody Inscripciones inscripcion) {

        Inscripciones nuevaInscripcion =
                inscripcionServicio.crearInscripcion(inscripcion);

        return ResponseEntity.ok(nuevaInscripcion);
    }

    // GET: Obtener todas las inscripciones
    @GetMapping
    public ResponseEntity<List<Inscripciones>> obtenerInscripciones() {

        List<Inscripciones> inscripciones =
                inscripcionServicio.obtenerInscripciones();

        return ResponseEntity.ok(inscripciones);
    }

    // GET: Obtener inscripción por ID
    @GetMapping("/{id}")
    public ResponseEntity<Inscripciones> obtenerInscripcionPorId(
            @PathVariable Long id) {

        Optional<Inscripciones> inscripcion =
                inscripcionServicio.obtenerInscripcionPorId(id);

        return inscripcion
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET: Obtener inscripciones por usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Inscripciones>> obtenerPorUsuario(
            @PathVariable String usuarioId) {

        List<Inscripciones> inscripciones =
                inscripcionServicio.obtenerInscripcionesPorUsuario(usuarioId);

        return ResponseEntity.ok(inscripciones);
    }

    // GET: Obtener inscripciones por curso
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<Inscripciones>> obtenerPorCurso(
            @PathVariable String cursoId) {

        List<Inscripciones> inscripciones =
                inscripcionServicio.obtenerInscripcionesPorCurso(cursoId);

        return ResponseEntity.ok(inscripciones);
    }

    // PUT: Actualizar inscripción
    @PutMapping("/{id}")
    public ResponseEntity<Inscripciones> actualizarInscripcion(
            @PathVariable Long id,
            @Valid @RequestBody Inscripciones inscripcionActualizada) {

        Optional<Inscripciones> inscripcion =
                inscripcionServicio.actualizarInscripcion(
                        id,
                        inscripcionActualizada);

        return inscripcion
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Eliminar inscripción
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarInscripcion(
            @PathVariable Long id) {

        boolean eliminado =
                inscripcionServicio.eliminarInscripcion(id);

        if (eliminado) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}