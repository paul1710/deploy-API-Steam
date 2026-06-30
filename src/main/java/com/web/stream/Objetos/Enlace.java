package com.web.stream.Objetos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter

public class Enlace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre visible del enlace
    @Column(nullable = false, length = 100)
    private String nombre;

    // URL del enlace
    @Column(nullable = false, length = 255)
    private String url;

    // Tipo de enlace: legal, red social, navegación, etc.
    @Column(length = 50)
    private String tipo;

    // Clase o nombre del icono
    @Column(length = 100)
    private String icono;

    // Estado del enlace
    @Column(nullable = false)
    private Boolean activo;

    // Relación con PiePagina
    @ManyToOne
    @JoinColumn(name = "pie_pagina_id", nullable = false) // (Revisa que el nombre de la columna sea el correcto)
    // 👉 LA LÍNEA MÁGICA PARA EVITAR EL BUCLE:
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({ "enlaces", "hibernateLazyInitializer", "handler" })
    private PieDePagina piePagina;

}
