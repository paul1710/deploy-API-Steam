package com.web.stream.Seguridad;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.web.stream.Objetos.Usuario;
import com.web.stream.Servicio.UsuarioServicio;

@Configuration
public class DataInitializer {

    // Ya no inyectamos el PasswordEncoder aquí, no hace falta
    @Bean
    public CommandLineRunner initUsuarios(UsuarioServicio usuarioServicio) {
        return args -> {
            String username = "admin";

            if (usuarioServicio.fyUsuarioUsername(username).isEmpty()) {
                Usuario admin = new Usuario();
                admin.setNombre("Administrador");
                admin.setCorreo("admin@factura.com");
                admin.setUsername("admin");

                // 👉 SOLUCIÓN: Mandamos la clave en texto plano.
                // El método crearUsuario() se encargará de encriptarla 1 sola vez.
                admin.setPassword("admin123");

                usuarioServicio.crearUsuario(admin);

                System.out.println("✅ Usuario admin creado correctamente");
            } else {
                System.out.println("ℹ️ El usuario admin ya existe");
            }
        };
    }
}