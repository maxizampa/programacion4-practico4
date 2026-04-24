package com.example.ejercicio4.repository;

import com.example.ejercicio4.model.Socio;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class SocioRepository {
    private final List<Socio> socios = new ArrayList<>();

    // Punto 4.1 este metodo debe estar en el repositorio
    public boolean existsByDni(String dni) {
        return socios.stream().anyMatch(s -> s.getDni().equals(dni));
    }

    public Socio save(Socio socio) {
        socios.add(socio);
        return socio;
    }
}