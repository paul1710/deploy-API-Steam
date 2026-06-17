package com.web.stream.Servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.web.stream.Objetos.Usuario;
import com.web.stream.Repositorios.UsuarioRepositorio;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServicio {
    
    // Al usar @RequiredArgsConstructor, declaramos las dependencias como 'final' y omitimos @Autowired
    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;

    public Usuario crearUsuario(Usuario usuario) {
        // Encriptar contraseña
        usuario.setPassword(
                passwordEncoder.encode(usuario.getPassword())
        );
        return usuarioRepositorio.save(usuario);
    }

    public List<Usuario> obtenerUsuarios(){
        return usuarioRepositorio.findAll();
    }

    public Usuario obtenerUsuarioPorId(Long id){
        return usuarioRepositorio.findById(id).orElse(null);
    }

    public void deleteUsuario(Long id){
        Usuario usuario = usuarioRepositorio.findById(id).orElse(null);
        if(usuario != null){
            usuarioRepositorio.delete(usuario);
        }
    }

    public Optional<Usuario> fyUsuarioUsername(String username){
        return usuarioRepositorio.findByUsername(username);
    }

    // --- NUEVO MÉTODO: ACTUALIZAR USUARIO CON ENCRIPTACIÓN ---
    public Usuario actualizarUsuario(Long id, Usuario usuarioActualizado) {
        return usuarioRepositorio.findById(id).map(usuario -> {
            
            // 1. Actualizamos los datos básicos
            usuario.setNombre(usuarioActualizado.getNombre());
            usuario.setCorreo(usuarioActualizado.getCorreo());
            usuario.setDireccion(usuarioActualizado.getDireccion());
            usuario.setUsername(usuarioActualizado.getUsername());

            // 2. Seguridad: Solo encriptamos y reemplazamos la contraseña si el usuario envía una nueva
            if (usuarioActualizado.getPassword() != null && !usuarioActualizado.getPassword().isBlank()) {
                String nuevaContraseniaEncriptada = passwordEncoder.encode(usuarioActualizado.getPassword());
                usuario.setPassword(nuevaContraseniaEncriptada);
            }
            
            // 3. Guardamos los cambios
            return usuarioRepositorio.save(usuario);
            
        }).orElseThrow(() -> new EntityNotFoundException("El usuario con ID " + id + " no existe"));
    }
}