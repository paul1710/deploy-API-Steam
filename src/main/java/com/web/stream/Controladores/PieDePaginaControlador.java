package com.web.stream.Controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.web.stream.Objetos.PieDePagina;
import com.web.stream.Servicio.PieDePaginaServicio;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/piepagina")
@CrossOrigin(origins = "*")
public class PieDePaginaControlador {

    @Autowired
    private PieDePaginaServicio piePaginaServicio;

    // Crear un nuevo pie de página
    @PostMapping
    public ResponseEntity<PieDePagina> crearPiePagina(
            @Valid @RequestBody PieDePagina piePagina) {

        PieDePagina nuevoPiePagina =
                piePaginaServicio.crearPieDePagina(piePagina);

        return ResponseEntity.ok(nuevoPiePagina);
    }

    // Listar pies de página
    @GetMapping
    public ResponseEntity<List<PieDePagina>> obtenerPiePaginas() {

        return ResponseEntity.ok(
                piePaginaServicio.obtenerPiePaginas()
        );
    }

    // Buscar pie de página por ID
    @GetMapping("/{id}")
    public ResponseEntity<PieDePagina> obtenerPiePaginaPorId(
            @PathVariable Long id) {

        PieDePagina piePagina =
                piePaginaServicio.obtenerPiePaginaPorId(id);

        if (piePagina == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(piePagina);
    }

    // Actualizar pie de página
    @PutMapping("/{id}")
    public ResponseEntity<PieDePagina> actualizarPiePagina(
            @PathVariable Long id,
            @Valid @RequestBody PieDePagina piePaginaActualizado) {

        PieDePagina piePagina =
                piePaginaServicio.actualizarPiePagina(
                        id,
                        piePaginaActualizado
                );

        if (piePagina == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(piePagina);
    }

    // Eliminar pie de página
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPiePagina(
            @PathVariable Long id) {

        PieDePagina piePagina =
                piePaginaServicio.obtenerPiePaginaPorId(id);

        if (piePagina == null) {
            return ResponseEntity.notFound().build();
        }

        piePaginaServicio.eliminarPiePagina(id);

        return ResponseEntity.noContent().build();
    }
}