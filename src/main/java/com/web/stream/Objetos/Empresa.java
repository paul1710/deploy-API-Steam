package com.web.stream.Objetos;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Empresa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 150, message = "La dirección no debe superar los 150 caracteres")
    @Column(nullable = false, length = 150)
    private String direccion;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "^[0-9]{7,10}$", message = "El teléfono debe tener entre 7 y 10 números")
    @Column(nullable = false, length = 10)
    private String telefono;

    @Size(max = 500, message = "La visión no debe superar los 500 caracteres")
    @Column(length = 500)
    private String vision;

    @Size(max = 500, message = "La misión no debe superar los 500 caracteres")
    @Column(length = 500)
    private String mision;

    @Size(max = 1000, message = "La descripción no debe superar los 1000 caracteres")
    @Column(length = 1000)
    private String descripcion;

    @Size(max = 255, message = "La URL del logo no debe superar los 255 caracteres")
    @Column(length = 255)
    private String logoUrl;

    @NotBlank(message = "El email es obligatorio")
    @Pattern(
        regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",
        message = "El correo no tiene un formato válido"
    )
    @Column(nullable = false, length = 100, unique = true)
    private String email;

      // RELACION CON PIE DE PAGINA
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pie_pagina_id")
    @JsonManagedReference
    private PieDePagina pieDePagina;
}
