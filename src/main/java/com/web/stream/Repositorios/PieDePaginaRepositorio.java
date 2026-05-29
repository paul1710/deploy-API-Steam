package com.web.stream.Repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.web.stream.Objetos.PieDePagina;

@Repository
public interface PieDePaginaRepositorio extends JpaRepository<PieDePagina, Long> {

    // Buscar pies de página activos
    List<PieDePagina> findByActivoTrue();

}