package com.web.stream.Repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.web.stream.Objetos.Enlace;

@Repository
public interface EnlaceRepositorio extends JpaRepository<Enlace, Long> {

    List<Enlace> findByActivoTrueOrderByOrdenAsc();
}