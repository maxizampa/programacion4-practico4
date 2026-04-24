package com.example.ejercicio4.dto;

import com.example.ejercicio4.validation.OnCreate;
import com.example.ejercicio4.validation.DniValido;


import lombok.Data;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@Data
public class SocioRequestDTO {

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "{socio.nombre.obligatorio}")
    private String nombre;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "{socio.apellido.obligatorio}")
    private String apellido;

    @DniValido(groups = OnCreate.class, message = "{socio.dni.invalido}") 
    @NotBlank(groups = OnCreate.class, message = "{socio.dni.obligatorio}")
    private String dni;

    @Email(groups = {OnCreate.class, OnUpdate.class}, message = "{socio.email.invalido}")
    @NotBlank(groups = OnCreate.class, message = "{socio.email.obligatorio}") 
    private String email;

    @NotBlank(groups = OnCreate.class, message = "{socio.password.obligatorio}")
    @Size(min = 8, groups = OnCreate.class, message = "{socio.password.tamaño}")
    private String password;

    @Valid 
    @NotNull(groups = OnCreate.class, message = "{socio.direccion.obligatorio}")
    private DireccionDTO direccion;
}