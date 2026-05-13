package com.web.stream.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.web.stream.Objetos.Categoria;

public interface CategoriaRepositorio extends JpaRepository<Categoria,Long>{
    Categoria findByNombre(String nombre);  
}
