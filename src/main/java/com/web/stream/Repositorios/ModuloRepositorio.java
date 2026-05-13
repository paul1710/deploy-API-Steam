package com.web.stream.Repositorios;

import com.web.stream.Objetos.Modulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ModuloRepositorio extends JpaRepository<Modulo, Long> {

    //buscar modulos y ordenarlos
    List<Modulo> findAllByOrderByOrdenAsc();

}