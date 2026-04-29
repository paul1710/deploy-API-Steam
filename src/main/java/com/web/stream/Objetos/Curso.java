package com.web.stream.Objetos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título del curso es obligatorio")
    @Size(min = 5, max = 150, message = "El título debe tener entre 5 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 2000, message = "La descripción no debe superar los 2000 caracteres")
    @Column(length = 2000)
    private String descripcion;

    @NotBlank(message = "El código del curso es obligatorio (ej. MAT-101)")
    @Column(nullable = false, unique = true, length = 20)
    private String codigo;

    @NotNull(message = "La duración en horas es obligatoria")
    @Min(value = 1, message = "La duración mínima es de 1 hora")
    private Integer duracionHoras;

    @NotBlank(message = "El nivel es obligatorio (Básico, Intermedio, Avanzado)")
    @Column(nullable = false)
    private String nivel;

    @Size(max = 500, message = "Los requisitos no deben superar los 500 caracteres")
    private String requisitos;

    @Column(name = "estado_activo")
    private boolean activo = true;
}
