package com.web.stream.Servicio;

import org.springframework.stereotype.Service;

import com.web.stream.Objetos.Inscripciones;
import com.web.stream.Repositorios.InscripcionRepositorio;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class InscripcionServicio {

    private final InscripcionRepositorio inscripcionRepositorio;

    // Constructor injection
    public InscripcionServicio(InscripcionRepositorio inscripcionRepositorio) {
        this.inscripcionRepositorio = inscripcionRepositorio;
    }

    // Crear inscripción
    public Inscripciones crearInscripcion(Inscripciones inscripcion) {
        if (inscripcion == null || inscripcion.getUsuarioId() == null || inscripcion.getCursoId() == null) {
            throw new IllegalArgumentException("UsuarioId y CursoId son obligatorios");
        }

        // Inicializar fecha de inscripción si no viene
        if (inscripcion.getFechaInscripcion() == null) {
            inscripcion.setFechaInscripcion(LocalDateTime.now());
        }

        // Inicializar estado por defecto si no viene
        if (inscripcion.getEstado() == null) {
            inscripcion.setEstado("PENDIENTE");
        }

        return inscripcionRepositorio.save(inscripcion);
    }

    // Obtener todas las inscripciones
    public List<Inscripciones> obtenerInscripciones() {
        return inscripcionRepositorio.findAll();
    }

    // Obtener inscripción por ID
    public Optional<Inscripciones> obtenerInscripcionPorId(Long id) {
        return inscripcionRepositorio.findById(id);
    }

    // Obtener inscripciones por usuario
    public List<Inscripciones> obtenerInscripcionesPorUsuario(String usuarioId) {
        return inscripcionRepositorio.findByUsuarioId(usuarioId);
    }

    // Obtener inscripciones por curso
    public List<Inscripciones> obtenerInscripcionesPorCurso(String cursoId) {
        return inscripcionRepositorio.findByCursoId(cursoId);
    }

    // Actualizar inscripción (solo campos no nulos)
    public Optional<Inscripciones> actualizarInscripcion(Long id, Inscripciones inscripcionActualizada) {
        return inscripcionRepositorio.findById(id).map(inscripcion -> {
            if (inscripcionActualizada.getEstado() != null) inscripcion.setEstado(inscripcionActualizada.getEstado());
            if (inscripcionActualizada.getObservaciones() != null) inscripcion.setObservaciones(inscripcionActualizada.getObservaciones());
            return inscripcionRepositorio.save(inscripcion);
        });
    }

    // Eliminar inscripción de forma segura
    public boolean eliminarInscripcion(Long id) {
        if (inscripcionRepositorio.existsById(id)) {
            inscripcionRepositorio.deleteById(id);
            return true;
        }
        return false;
    }
}