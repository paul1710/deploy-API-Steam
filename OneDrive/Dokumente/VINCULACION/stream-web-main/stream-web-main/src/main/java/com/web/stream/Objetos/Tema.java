package com.web.stream.Objetos;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "temas")
public class Tema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;

    // Relación: Muchos temas pertenecen a un Módulo
    @ManyToOne
    @JoinColumn(name = "modulo_id")
    private Modulo modulo;

    // Relación: Un tema tiene muchas actividades
    @OneToMany(mappedBy = "tema", cascade = CascadeType.ALL)
    private List<Actividades> actividades;

    // Constructores, Getters y Setters
    public Tema() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Modulo getModulo() { return modulo; }
    public void setModulo(Modulo modulo) { this.modulo = modulo; }
    public List<Actividades> getActividades() { return actividades; }
    public void setActividades(List<Actividades> actividades) { this.actividades = actividades; }
}