package com.web.stream.Objetos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
public class PieDePagina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre o título del pie de página
    @Column(nullable = false, length = 100)
    private String titulo;

    // Descripción o texto institucional
    @Column(columnDefinition = "TEXT")
    private String descripcion;

    // Ruta o URL del logo
    @Column(length = 255)
    private String logo;

    // Dirección de contacto
    @Column(length = 200)
    private String direccion;

    // Teléfono de contacto
    @Column(length = 20)
    private String telefono;

    // Correo electrónico
    @Column(length = 100)
    private String correo;

    // Texto de derechos reservados
    @Column(length = 150)
    private String copyright;

    // Estado del footer
    @Column(nullable = false)
    private Boolean activo;

    // Relación con Empresa
    @OneToOne(mappedBy = "pieDePagina")
    @JsonBackReference
    private Empresa empresa;

    // Relación con Enlaces
    @OneToMany(mappedBy = "piePagina", cascade = CascadeType.ALL)
    private List<Enlace> enlaces;
}