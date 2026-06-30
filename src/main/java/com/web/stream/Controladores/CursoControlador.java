package com.web.stream.Controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.web.stream.Objetos.Curso;
import com.web.stream.Servicio.CursoServicio;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "*")
public class CursoControlador {

    @Autowired
    private CursoServicio cursoServicio;

    // POST: Crear curso
    @PostMapping
    public ResponseEntity<Curso> crearCurso(@Valid @RequestBody Curso curso) {
        Curso nuevoCurso = cursoServicio.crearCurso(curso);
        return ResponseEntity.ok(nuevoCurso);
    }

    // GET: Listar todos los cursos
    @GetMapping
    public ResponseEntity<List<Curso>> obtenerCursos() {
        return ResponseEntity.ok(cursoServicio.obtenerCursos());
    }

    // GET: Buscar curso por ID
    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtenerCursoPorId(@PathVariable Long id) {
        Curso curso = cursoServicio.obtenerCursoPorId(id);

        if (curso == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(curso);
    }

    // GET: Buscar por título exacto
    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<Curso> obtenerCursoPorTitulo(@PathVariable String titulo) {
        Curso curso = cursoServicio.obtenerCursoPorTitulo(titulo);

        if (curso == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(curso);
    }

    // GET: Buscar por código
    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<Curso> obtenerCursoPorCodigo(@PathVariable String codigo) {
        Curso curso = cursoServicio.obtenerCursoPorCodigo(codigo);

        if (curso == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(curso);
    }

    // GET: Listar los cursos que pertenecen a una empresa (unidad educativa)
    @GetMapping("/empresa/{empresaId}")
    public ResponseEntity<List<Curso>> obtenerCursosPorEmpresa(@PathVariable Long empresaId) {
        return ResponseEntity.ok(cursoServicio.obtenerCursosPorEmpresa(empresaId));
    }

    // PUT: Actualizar curso
    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizarCurso(
            @PathVariable Long id,
            @Valid @RequestBody Curso cursoActualizado) {

        Curso curso = cursoServicio.actualizarCurso(id, cursoActualizado);

        if (curso == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(curso);
    }

    // DELETE: Eliminar curso
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCurso(@PathVariable Long id) {
        Curso curso = cursoServicio.obtenerCursoPorId(id);

        if (curso == null) {
            return ResponseEntity.notFound().build();
        }

        cursoServicio.eliminarCurso(id);
        return ResponseEntity.noContent().build();
    }
}