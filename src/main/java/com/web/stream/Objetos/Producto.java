package com.web.stream.Objetos;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Pattern;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_producto;

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre_producto;

    @Size(max = 1000, message = "La descripción no debe superar los 1000 caracteres")
    @Column(length = 1000)
    private String descripcion_producto;

    

    @NotBlank(message = "El email es obligatorio")
    @Pattern(
        regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",
        message = "El correo no tiene un formato válido"
    )
    @Column(nullable = false, length = 100, unique = true)
    private String email;
}
