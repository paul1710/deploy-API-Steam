package com.web.stream.Objetos;

import java.time.LocalDateTime;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
public class Inscripciones {

   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  

    @NotBlank(message = "El ID del usuario es obligatorio")
    private String usuarioId;  

    @NotBlank(message = "El ID del curso es obligatorio")
    private String cursoId;    
    @NotNull(message = "La fecha de inscripción es obligatoria")
    private LocalDateTime fechaInscripcion; 

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "PENDIENTE|CONFIRMADA|CANCELADA", 
             message = "El estado debe ser PENDIENTE, CONFIRMADA o CANCELADA")
    private String estado;    


    private String observaciones; 

}
    

