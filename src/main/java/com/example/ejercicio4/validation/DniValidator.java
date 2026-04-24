package com.example.ejercicio4.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DniValidator implements ConstraintValidator<DniValido, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return false;
        // Punto 3: Expresión regular para 7 u 8 digitos numero 
        return value.matches("\\d{7,8}");
    }
}