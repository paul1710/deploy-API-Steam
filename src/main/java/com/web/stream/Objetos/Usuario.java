package com.web.stream.Objetos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter

public class Usuario {
    

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Usualmente generado automáticamente


    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe tener un formato válido")
    private String email;


    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, max = 50, message = "La contraseña debe tener entre 8 y 50 caracteres")
    // Puedes agregar más validaciones de complejidad con regex si deseas
    private String contrasena;


    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50, message = "El nombre no puede exceder 50 caracteres")
    private String nombre;


    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 50, message = "El apellido no puede exceder 50 caracteres")
    private String apellido;


    @NotBlank(message = "La fecha de nacimiento es obligatoria")
    // Se recomienda usar LocalDate en lugar de String
    // @Past indica que la fecha debe ser anterior al presente
    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "La fecha de nacimiento debe tener el formato YYYY-MM-DD")
    private String fechaNacimiento;


    @NotBlank(message = "El género es obligatorio")
    @Pattern(regexp = "Masculino|Femenino|Otro", message = "El género debe ser Masculino, Femenino o Otro")
    private String genero;


    @NotBlank(message = "El rol es obligatorio")
    @Pattern(regexp = "ADMIN|USUARIO|INVITADO", message = "El rol debe ser ADMIN, USUARIO o INVITADO")
    private String rol;


    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "ACTIVO|INACTIVO|BLOQUEADO", message = "El estado debe ser ACTIVO, INACTIVO o BLOQUEADO")
    private String estado;


    @NotBlank(message = "La fecha de registro es obligatoria")
    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "La fecha de registro debe tener el formato YYYY-MM-DD")
    private String fechaRegistro;


    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "La última conexión debe tener el formato YYYY-MM-DD")
    private String ultimaConexion;


}
