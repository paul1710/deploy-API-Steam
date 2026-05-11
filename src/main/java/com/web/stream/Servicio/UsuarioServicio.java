package com.web.stream.Servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.web.stream.Objetos.Usuario;
import com.web.stream.Repositorios.UsuarioRepositorio;

@Service
public class UsuarioServicio {

    private final UsuarioRepositorio usuarioRepositorio;

    public UsuarioServicio(UsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
    }

    // Crear usuario
    public Usuario crearUsuario(Usuario usuario) {
        if (usuario == null || usuario.getEmail() == null || usuario.getContrasena() == null) {
            throw new IllegalArgumentException("Email y contraseña son obligatorios");
        }
        return usuarioRepositorio.save(usuario);
    }

    // Obtener todos los usuarios
    public List<Usuario> obtenerUsuarios() {
        return usuarioRepositorio.findAll();
    }

    // Obtener por ID
    public Optional<Usuario> obtenerUsuarioPorId(Long id) {
        return usuarioRepositorio.findById(id);
    }

    // Obtener por email
    public Optional<Usuario> obtenerUsuarioPorEmail(String email) {
        return usuarioRepositorio.findByEmail(email);
        
    }

    // Actualizar usuario (solo campos no nulos)
    public Optional<Usuario> actualizarUsuario(Long id, Usuario usuarioActualizado) {
        return usuarioRepositorio.findById(id).map(usuario -> {
            if (usuarioActualizado.getNombre() != null) usuario.setNombre(usuarioActualizado.getNombre());
            if (usuarioActualizado.getApellido() != null) usuario.setApellido(usuarioActualizado.getApellido());
            if (usuarioActualizado.getContrasena() != null) usuario.setContrasena(usuarioActualizado.getContrasena());
            if (usuarioActualizado.getEmail() != null) usuario.setEmail(usuarioActualizado.getEmail());
            if (usuarioActualizado.getGenero() != null) usuario.setGenero(usuarioActualizado.getGenero());
            if (usuarioActualizado.getRol() != null) usuario.setRol(usuarioActualizado.getRol());
            if (usuarioActualizado.getEstado() != null) usuario.setEstado(usuarioActualizado.getEstado());
            if (usuarioActualizado.getFechaNacimiento() != null) usuario.setFechaNacimiento(usuarioActualizado.getFechaNacimiento());
            if (usuarioActualizado.getUltimaConexion() != null) usuario.setUltimaConexion(usuarioActualizado.getUltimaConexion());
            return usuarioRepositorio.save(usuario);
        });
    }

    // Eliminar usuario de forma segura
    public boolean eliminarUsuario(Long id) {
        if (usuarioRepositorio.existsById(id)) {
            usuarioRepositorio.deleteById(id);
            return true;
        }
        return false;
    }
}