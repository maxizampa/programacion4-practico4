//validacion personalizada para el campo dni

package com.example.ejercicio4.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = DniValidator.class)
public @interface DniValido {
    //mensaje por defecto 
    String message() default "{dni.invalido}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}