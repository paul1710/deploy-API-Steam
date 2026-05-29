package com.web.stream.Controladores;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.web.stream.DTO.LoginRequest;
import com.web.stream.Objetos.Usuario;
import com.web.stream.Seguridad.JwtUtil;
import com.web.stream.Servicio.UsuarioServicio;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/login")
@RequiredArgsConstructor

public class LoginControlador {
    @Autowired
    private final UsuarioServicio usuarioServicio;
    @Autowired
    private final JwtUtil jwtUtil;
    @Autowired
    private final PasswordEncoder passwordEncoder;

    

   @PostMapping
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        System.out.println("🔐 Intento de login: " + request.getUsername());

        Usuario usuario = usuarioServicio.fyUsuarioUsername(request.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        }

        String token = jwtUtil.generarToken(request.getUsername());

        return ResponseEntity.ok(Map.of("token", token));
    }
}