package com.web.stream.Controladores;

import com.web.stream.DTO.ContactoDTO;
import com.web.stream.Servicio.EmailServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contacto")
@CrossOrigin(origins = "http://localhost:4200") // Conexión directa con Angular
public class ContactoControlador {

    @Autowired
    private EmailServicio emailServicio;

    @PostMapping("/enviar")
    public ResponseEntity<?> enviarMensaje(@RequestBody ContactoDTO contacto) {
        try {
            emailServicio.enviarCorreoContacto(contacto);
            return ResponseEntity.ok().body("{\"mensaje\": \"Correo enviado con éxito\"}");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("{\"error\": \"Error al enviar: " + e.getMessage() + "\"}");
        }
    }
}