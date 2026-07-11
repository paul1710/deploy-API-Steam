package com.web.stream.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.web.stream.Objetos.Galeria;

@Repository
public interface GaleriaRepositorio extends JpaRepository<Galeria, Long> {
}