package com.example.ejercicio4.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Direccion {
    private String calle;
    private String ciudad;
    private String provincia;
    private String codigoPostal;
}