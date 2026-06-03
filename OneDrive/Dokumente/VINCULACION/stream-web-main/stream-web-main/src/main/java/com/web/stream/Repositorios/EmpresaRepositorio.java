package com.web.stream.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.web.stream.Objetos.Empresa;

public interface EmpresaRepositorio extends JpaRepository<Empresa,Long>{
    Empresa findByNombre(String nombre);
    Empresa findByEmail(String email);
}
