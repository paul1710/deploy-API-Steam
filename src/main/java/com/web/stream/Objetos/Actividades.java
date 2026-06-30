package com.web.stream.Objetos;

import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Actividades {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "material_url")
    private String materialUrl;

    // Relación de la actividad con el módulo
    @ManyToOne
    @JoinColumn(name = "id_modulo", nullable = false) // Revisa si tu columna se llama id_modulo o modulo_id
    // 👉 LA LÍNEA MÁGICA: Deja pasar los datos del módulo pero frena el bucle de
    // actividades
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({ "actividades", "hibernateLazyInitializer", "handler" })
    private Modulo modulo;
}