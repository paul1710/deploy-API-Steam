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
import jakarta.validation.constraints.NotBlank;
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

    @NotBlank(message = "La descripción general es obligatoria")
    @Size(max = 2000, message = "La descripción no debe superar los 2000 caracteres")
    @Column(nullable = false, length = 2000)
    private String descripcion;

    @Size(max = 2000, message = "La información de actividades no debe superar los 2000 caracteres")
    @Column(length = 2000)
    private String informacionActividades;

    @Size(max = 100, message = "La modalidad no debe superar los 100 caracteres")
    @Column(length = 100)
    private String modalidad; 

    // Mantenemos la relación para agruparlo
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    //Relacion cursos con modulo
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    private List<Modulo> modulos;
}