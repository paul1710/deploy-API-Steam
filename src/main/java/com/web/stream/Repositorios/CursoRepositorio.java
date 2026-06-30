package com.web.stream.Repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.web.stream.Objetos.Curso;

public interface CursoRepositorio extends JpaRepository<Curso,Long>{
    Curso findByTitulo(String titulo);
    Curso findByCodigo(String codigo);
    List<Curso> findByEmpresaId(Long empresaId);
}