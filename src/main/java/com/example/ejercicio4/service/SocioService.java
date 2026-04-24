package com.example.ejercicio4.service;


import com.example.ejercicio4.dto.DireccionDTO;
import com.example.ejercicio4.dto.SocioRequestDTO;
import com.example.ejercicio4.dto.SocioResponseDTO;
import com.example.ejercicio4.exception.DniDuplicadoException;
import com.example.ejercicio4.model.Socio;
import com.example.ejercicio4.repository.SocioRepository;
import com.example.ejercicio4.model.Direccion;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

@Service
public class SocioService {

    private final SocioRepository socioRepository;

    public SocioService(SocioRepository socioRepository) {
        this.socioRepository = socioRepository;
    }

    public SocioResponseDTO crearSocio(SocioRequestDTO dto) {
        // PUNTO 4: Validación programática del dni
        if (socioRepository.existsByDni(dto.getDni())) {
            throw new DniDuplicadoException("El DNI ingresado ya se encuentra registrado en el sistema.");
        }

        // 2. Mapeo Manual: RequestDTO -> Entidad (Model)
        Socio socio = new Socio();
        socio.setNombre(dto.getNombre());
        socio.setApellido(dto.getApellido());
        socio.setDni(dto.getDni());
        socio.setEmail(dto.getEmail());
        socio.setPassword(dto.getPassword()); // En la realidad se encriptaría
        socio.setFechaRegistro(LocalDateTime.now());
        
        // Simulamos una fecha de vencimiento para el cálculo
        socio.setFechaVencimientoMembresia(LocalDate.now().plusMonths(1));


        if (dto.getDireccion() != null) {

            Direccion modelDir;
            
            modelDir = new Direccion();
            modelDir.setCalle(dto.getDireccion().getCalle());
            modelDir.setCiudad(dto.getDireccion().getCiudad());
            modelDir.setProvincia(dto.getDireccion().getProvincia());
            modelDir.setCodigoPostal(dto.getDireccion().getCodigoPostal());
            socio.setDireccion(modelDir);
        }

        // 3. persitencia en memoria
        socioRepository.save(socio);

        // 4. Mapeo Manual: Entidad a SocioResponseDTO (Punto 5)
        return mapearAResponse(socio);
    }
    private SocioResponseDTO mapearAResponse(Socio socio) {
        SocioResponseDTO response = new SocioResponseDTO();
        response.setId(101L); // ID generado
        response.setNombre(socio.getNombre());
        response.setApellido(socio.getApellido());
        response.setEmail(socio.getEmail());
        response.setFechaRegistro(socio.getFechaRegistro());

        // LOGICA DEL PUNTO 5: Calcular estado
        LocalDate vencimiento = socio.getFechaVencimientoMembresia();
        if (vencimiento == null) {
            response.setEstadoMembresia("SIN MEMBRESIA");
        } else if (vencimiento.isAfter(LocalDate.now())) {
            response.setEstadoMembresia("ACTIVO");
        } else {
            response.setEstadoMembresia("VENCIDO");
        }

        // Mapeo de direccion
        if (socio.getDireccion() != null) {
            DireccionDTO dirDto = new DireccionDTO();
            dirDto.setCalle(socio.getDireccion().getCalle());
            dirDto.setCiudad(socio.getDireccion().getCiudad());
            //completar campos
            response.setDireccion(dirDto);
        }

        return response;
    }
}
