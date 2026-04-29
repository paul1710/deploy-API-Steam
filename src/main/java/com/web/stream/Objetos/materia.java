package com.web.stream.Objetos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la materia es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El código es obligatorio")
    @Size(min = 3, max = 10, message = "El código debe tener entre 3 y 10 caracteres")
    @Column(nullable = false, length = 10, unique = true)
    private String codigo;

    @Size(max = 500, message = "La descripción no debe superar los 500 caracteres")
    @Column(length = 500)
    private String descripcion;

    @Min(value = 1, message = "Los créditos deben ser mínimo 1")
    @Max(value = 10, message = "Los créditos no deben superar 10")
    @Column(nullable = false)
    private int creditos;

    @NotBlank(message = "El docente es obligatorio")
    @Size(max = 100, message = "El nombre del docente no debe superar los 100 caracteres")
    @Column(nullable = false, length = 100)
    private String docente;

    @NotBlank(message = "El horario es obligatorio")
    @Size(max = 100, message = "El horario no debe superar los 100 caracteres")
    @Column(nullable = false, length = 100)
    private String horario;

    @Pattern(regexp = "^(Presencial|Virtual|Híbrido)$", message = "Modalidad inválida")
    @Column(nullable = false, length = 20)
    private String modalidad;
}
