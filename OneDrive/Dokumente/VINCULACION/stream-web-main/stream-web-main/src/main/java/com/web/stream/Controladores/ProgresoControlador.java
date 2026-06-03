package com.web.stream.Controladores;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.web.stream.Objetos.Progreso;
import com.web.stream.Servicio.ProgresoServicio;

@RestController
@RequestMapping("/api/progresos")
public class ProgresoControlador {

    @Autowired
    private ProgresoServicio progresoServicio;

    @GetMapping
    public List<Progreso> listarTodo() {
        return progresoServicio.obtenerTodosLosProgresos();
    }

    // Buscar el progreso de un usuario específico en todos sus cursos
    @GetMapping("/usuario/{usuarioId}")
    public List<Progreso> listarPorUsuario(@PathVariable Long usuarioId) {
        return progresoServicio.obtenerProgresoPorUsuario(usuarioId);
    }

    @PostMapping
    public ResponseEntity<Progreso> crear(@RequestBody Progreso progreso) {
        return ResponseEntity.ok(progresoServicio.crearProgreso(progreso));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Progreso> actualizar(@PathVariable Long id, @RequestBody Progreso progreso) {
        Progreso actualizado = progresoServicio.actualizarProgreso(id, progreso);
        return actualizado != null ? ResponseEntity.ok(actualizado) : ResponseEntity.notFound().build();
    }
}
