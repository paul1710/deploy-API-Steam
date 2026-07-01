package com.web.stream.Servicio;

import com.web.stream.DTO.ContactoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailServicio {

    @Autowired
    private JavaMailSender mailSender;

    @Async
    public void enviarCorreoContacto(ContactoDTO contacto) {
        SimpleMailMessage message = new SimpleMailMessage();
        
        // AQUÍ pones el correo del administrador (ej. el de outlook o el institucional de la U)
        message.setTo("jandriel.arias@est.ucacue.edu.ec"); 
        
        message.setSubject("Contacto Web: " + contacto.getAsunto());
        
        String cuerpo = "Hola Administración,\n\n" +
                        "Has recibido un nuevo mensaje desde el formulario web:\n\n" +
                        "• Nombre del remitente: " + contacto.getNombre() + "\n" +
                        "• Correo de contacto directo: " + contacto.getCorreo() + "\n\n" +
                        "Mensaje:\n" + contacto.getMensaje();
        
        message.setText(cuerpo);
        
        // Al dar clic en "Responder" desde el correo, irá directo al correo del cliente
        message.setReplyTo(contacto.getCorreo()); 

        mailSender.send(message);
    }
}