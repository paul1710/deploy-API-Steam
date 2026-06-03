package com.web.stream.Repositorios;

import com.web.stream.Objetos.Tema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TemaRepositorio extends JpaRepository<Tema, Long> {
}