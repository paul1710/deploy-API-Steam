package com.web.stream.Repositorios;

import com.web.stream.Objetos.Actividades;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActividadesRepositorio extends JpaRepository<Actividades, Long> {
}