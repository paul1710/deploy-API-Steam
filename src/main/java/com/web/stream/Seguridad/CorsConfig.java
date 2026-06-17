package com.web.stream.Seguridad;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        // 1. Permitimos el uso de credenciales (Tokens)
        configuration.setAllowCredentials(true);

        // 2. 👉 SOLUCIÓN: Ponemos la URL exacta de tu Angular en lugar del "*"
        configuration.setAllowedOrigins(List.of("http://localhost:4200"));

        // 3. 👉 IMPORTANTE: Angular necesita permisos para estos métodos y cabeceras
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("Origin", "Content-Type", "Accept", "Authorization"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}