package com.web.stream.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.web.stream.Objetos.Rol;
public interface RolRepositorio extends JpaRepository<Rol, Long> {
    
    Rol findByNombre(String nombre);
    

    
}
