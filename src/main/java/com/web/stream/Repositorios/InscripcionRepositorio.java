package com.web.stream.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.web.stream.Objetos.Inscripciones;

import java.util.List;

public interface InscripcionRepositorio extends JpaRepository<Inscripciones, Long> {

    List<Inscripciones> findByUsuarioId(String usuarioId);

    List<Inscripciones> findByCursoId(String cursoId);
    

}