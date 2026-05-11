package com.web.stream.Repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.web.stream.Objetos.Usuario;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    Usuario findByNombre(String nombre);

}