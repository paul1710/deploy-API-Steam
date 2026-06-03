package com.web.stream.Objetos;

import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Modulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    // Determina la posición del módulo en el curso (1, 2, 3...)
    @Column(nullable = false)
    private Integer orden;

    // Relacion modulo con curso
    @ManyToOne
    @JoinColumn(name = "id_curso", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    private Curso curso;

    // Relacion modulo con actividades
    @jakarta.persistence.OneToMany(mappedBy = "modulo", cascade = jakarta.persistence.CascadeType.ALL)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    private java.util.List<Actividades> actividades;
}