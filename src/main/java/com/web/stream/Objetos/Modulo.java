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
import com.fasterxml.jackson.annotation.JsonIgnore;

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

    @Column(nullable = false)
    private Integer orden;

    // Relacion modulo con curso
    @ManyToOne
    @JoinColumn(name = "id_curso", nullable = false)
    // 👉 REEMPLAZA EL JsonIgnore POR ESTO:
    @com.fasterxml.jackson.annotation.JsonProperty(access = com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY)
    private Curso curso;

    // 👉 Dejamos libre esta lista para que devuelva sus actividades
    @jakarta.persistence.OneToMany(mappedBy = "modulo", cascade = jakarta.persistence.CascadeType.ALL)
    private java.util.List<Actividades> actividades;
}