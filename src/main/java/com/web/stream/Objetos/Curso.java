package com.web.stream.Objetos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 3, max = 150, message = "El título debe tener entre 3 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String titulo;

    @NotBlank(message = "El código es obligatorio")
    @Size(max = 20, message = "El código no debe superar los 20 caracteres")
    @Column(nullable = false, length = 20, unique = true)
    private String codigo;

    @NotNull(message = "La duración en horas es obligatoria")
    @Min(value = 1, message = "La duración mínima es de 1 hora")
    @Column(nullable = false)
    private Integer duracionHoras;

    @NotNull(message = "Los créditos son obligatorios")
    @Min(value = 0, message = "Los créditos no pueden ser negativos")
    @Column(nullable = false)
    private Integer creditos;

    @NotBlank(message = "El nivel es obligatorio")
    @Size(max = 50, message = "El nivel no debe superar los 50 caracteres")
    @Column(nullable = false, length = 50)
    private String nivel;

    @Size(max = 1000, message = "Los requisitos no deben superar los 1000 caracteres")
    @Column(length = 1000)
    private String requisitos;

    // Relación: Muchos Cursos pertenecen a una Categoría
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    //Relacion cursos con modulo
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    private List<Modulo> modulos;
}