package com.web.stream.Controladores;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.web.stream.Objetos.Actividades;
import com.web.stream.Servicio.ActividadesServicio;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/actividades")
@CrossOrigin(origins = "*")
public class ActividadesControlador {

    @Autowired
    private ActividadesServicio actividadesServicio;

    @PostMapping
    public ResponseEntity<Actividades> crearActividad(@Valid @RequestBody Actividades actividad) {
        Actividades nuevaActividad = actividadesServicio.crearActividad(actividad);
        return ResponseEntity.ok(nuevaActividad);
    }

    @GetMapping
    public ResponseEntity<List<Actividades>> obtenerActividades() {
        return ResponseEntity.ok(actividadesServicio.obtenerActividades());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Actividades> obtenerActividadPorId(@PathVariable Long id) {
        Actividades actividad = actividadesServicio.obtenerActividadPorId(id);

        if (actividad == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actividad);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Actividades> actualizarActividad(
            @PathVariable Long id,
            @Valid @RequestBody Actividades actividadActualizada) {

        Actividades actividad = actividadesServicio.actualizarActividad(id, actividadActualizada);

        if (actividad == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actividad);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarActividad(@PathVariable Long id) {
        Actividades actividad = actividadesServicio.obtenerActividadPorId(id);
        if (actividad == null) {
            return ResponseEntity.notFound().build();
        }
        actividadesServicio.eliminarActividad(id);
        return ResponseEntity.noContent().build();
    }
}