package com.example.ejercicio4.controller;

import com.example.ejercicio4.dto.*;

import com.example.ejercicio4.validation.OnCreate;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/socios")
public class SocioController {

    @PostMapping
    public ResponseEntity<?> crear(@Validated(OnCreate.class) @RequestBody SocioRequestDTO dto) {
        // Aquí Spring solo mira las anotaciones que tengan OnCreate.class
        return ResponseEntity.ok("Socio creado con éxito");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, 
                                       @Validated(OnUpdate.class) @RequestBody SocioRequestDTO dto) {
        // Aquí Spring ignora DNI y Password porque no tienen OnUpdate.class
        return ResponseEntity.ok("Socio actualizado");
    }
}