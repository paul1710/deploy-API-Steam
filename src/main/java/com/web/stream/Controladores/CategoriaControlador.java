package com.web.stream.Controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.web.stream.Objetos.Categoria;
import com.web.stream.Servicio.CategoriaServicio;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*")
public class CategoriaControlador {

    @Autowired
    private CategoriaServicio categoriaServicio;

    // POST: Crear categoría
    @PostMapping
    public ResponseEntity<Categoria> crearCategoria(@Valid @RequestBody Categoria categoria) {
        Categoria nuevaCategoria = categoriaServicio.crearCategoria(categoria);
        return ResponseEntity.ok(nuevaCategoria);
    }

    // GET: Listar todas las categorías
    @GetMapping
    public ResponseEntity<List<Categoria>> obtenerCategorias() {
        return ResponseEntity.ok(categoriaServicio.obtenerCategorias());
    }

    // GET: Buscar categoría por ID
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> obtenerCategoriaPorId(@PathVariable Long id) {
        Categoria categoria = categoriaServicio.obtenerCategoriaPorId(id);

        if (categoria == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(categoria);
    }

    // GET: Buscar por nombre exacto
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<Categoria> obtenerCategoriaPorNombre(@PathVariable String nombre) {
        Categoria categoria = categoriaServicio.obtenerCategoriaPorNombre(nombre);

        if (categoria == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(categoria);
    }

    // PUT: Actualizar categoría
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> actualizarCategoria(
            @PathVariable Long id,
            @Valid @RequestBody Categoria categoriaActualizada) {

        Categoria categoria = categoriaServicio.actualizarCategoria(id, categoriaActualizada);

        if (categoria == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(categoria);
    }

    // DELETE: Eliminar categoría
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Long id) {
        Categoria categoria = categoriaServicio.obtenerCategoriaPorId(id);

        if (categoria == null) {
            return ResponseEntity.notFound().build();
        }

        categoriaServicio.eliminarCategoria(id);
        return ResponseEntity.noContent().build();
    }
}