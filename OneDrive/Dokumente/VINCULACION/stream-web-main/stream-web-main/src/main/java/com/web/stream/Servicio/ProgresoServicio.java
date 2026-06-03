package com.web.stream.Servicio;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.web.stream.Objetos.Progreso;
import com.web.stream.Repositorios.ProgresoRepositorio;
import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class ProgresoServicio {
    
    @Autowired
    public ProgresoRepositorio progresoRepositorio;

    public Progreso crearProgreso(Progreso progreso){
        progreso.setUltimaInteraccion(LocalDateTime.now());
        return progresoRepositorio.save(progreso);
    }

    public List<Progreso> obtenerTodosLosProgresos() {
        return progresoRepositorio.findAll();
    }

    public Progreso obtenerProgresoPorId(Long id) {
        return progresoRepositorio.findById(id).orElse(null);
    }

    public List<Progreso> obtenerProgresoPorUsuario(Long usuarioId) {
        return progresoRepositorio.findByUsuarioId(usuarioId);
    }

    public Progreso obtenerProgresoUsuarioEnCurso(Long usuarioId, Long cursoId) {
        return progresoRepositorio.findByUsuarioIdAndCursoId(usuarioId, cursoId);
    }

    public void eliminarProgreso(Long id) {
        progresoRepositorio.deleteById(id);
    }

    public Progreso actualizarProgreso(Long id, Progreso progresoActualizado) {
        Optional<Progreso> progresoExistente = progresoRepositorio.findById(id);
        if (progresoExistente.isPresent()) {
            Progreso progreso = progresoExistente.get();
            progreso.setPorcentaje(progresoActualizado.getPorcentaje());
            progreso.setCompletado(progresoActualizado.getPorcentaje() >= 100);
            progreso.setUltimaInteraccion(LocalDateTime.now());
            // Nota: El usuario y el curso no suelen cambiarse en una actualización de progreso
            return progresoRepositorio.save(progreso);
        } else {
            return null;
        }
    }
}
