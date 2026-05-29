package com.web.stream.Repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.web.stream.Objetos.Enlace;

@Repository
public interface EnlaceRepositorio extends JpaRepository<Enlace, Long> {

    // Buscar enlaces de un pie de página ordenados
    List<Enlace> findByPiePaginaIdOrderByOrdenAsc(Long piePaginaId);

    // Buscar enlaces activos ordenados
    List<Enlace> findByActivoTrueOrderByOrdenAsc();}