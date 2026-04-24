package com.example.ejercicio4.model;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Socio {
    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String email;
    private String password;
    private LocalDate fechaNacimiento;
    private LocalDateTime fechaRegistro;
    // interno
    private LocalDate fechaVencimientoMembresia;
    
    private Direccion direccion;
}