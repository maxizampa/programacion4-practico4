package com.example.ejercicio4.controller;

import com.example.ejercicio4.dto.*;
import com.example.ejercicio4.service.SocioService;
import com.example.ejercicio4.validation.OnCreate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/socios")
public class SocioController {

    @Autowired
    private SocioService service;

    @PostMapping
    public ResponseEntity<SocioResponseDTO> registrar(@Validated(OnCreate.class) @RequestBody SocioRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearSocio(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SocioResponseDTO> actualizar(@PathVariable Long id, 
                                                     @Validated(OnUpdate.class) @RequestBody SocioRequestDTO dto) {
        return ResponseEntity.ok().build();
    }
}