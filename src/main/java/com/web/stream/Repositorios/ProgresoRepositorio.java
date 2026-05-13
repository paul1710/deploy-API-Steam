package com.web.stream.Repositorios;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.web.stream.Objetos.Progreso;

public interface ProgresoRepositorio extends JpaRepository<Progreso, Long> {

    List<Progreso> findByUsuarioId(Long usuarioId);

    Progreso findByUsuarioIdAndCursoId(Long usuarioId, Long cursoId);
    
}
