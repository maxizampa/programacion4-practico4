package com.example.ejercicio4.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// validacion en cascada
@Data
public class DireccionDTO {
    @NotBlank(message = "{direccion.calle.obligatoria}")
    @Size(min = 5, max =150 , message = "{direccion.calle.tamaño}")
    private String calle;

    @NotBlank(message = "{direccion.ciudad.obligatoria}")
    @Size(min = 3, max =80 , message = "{direccion.ciudad.tamaño}")
    private String ciudad;

    @NotBlank(message = "{direccion.provincia.obligatoria}")
    private String provincia;

    @Pattern(regexp = "\\d{4}", message = "{direccion.cp.formato}")
    private String codigoPostal;

}
