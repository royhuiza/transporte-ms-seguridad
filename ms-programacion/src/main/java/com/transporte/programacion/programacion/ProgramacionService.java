package com.transporte.programacion.programacion;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;

@Service
public class ProgramacionService {

    private final Map<Integer, ProgramacionResponse> programaciones = Map.of(
            101, new ProgramacionResponse(101, "B001", LocalDate.now().plusDays(1), LocalTime.of(8, 0), "Tacna", "Lima", new BigDecimal("85.00"), 20, "DISPONIBLE"),
            102, new ProgramacionResponse(102, "B002", LocalDate.now().plusDays(2), LocalTime.of(10, 30), "Tacna", "Arequipa", new BigDecimal("45.00"), 14, "DISPONIBLE"),
            103, new ProgramacionResponse(103, "B003", LocalDate.now().plusDays(3), LocalTime.of(15, 0), "Tacna", "Cusco", new BigDecimal("110.00"), 8, "DISPONIBLE"),
            104, new ProgramacionResponse(104, "B004", LocalDate.now().plusDays(4), LocalTime.of(8, 30), "Tacna", "Moquegua", new BigDecimal("30.00"), 30, "DISPONIBLE"),
            105, new ProgramacionResponse(105, "B005", LocalDate.now().minusDays(1), LocalTime.of(6, 0), "Tacna", "Ilo", new BigDecimal("35.00"), 0, "CERRADA")
    );

    public ProgramacionResponse validar(Integer idProg) {
        ProgramacionResponse programacion = programaciones.get(idProg);
        if (programacion == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe la programación con ID: " + idProg);
        }
        if (!"DISPONIBLE".equalsIgnoreCase(programacion.estado())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La programación no está disponible: " + idProg);
        }
        if (programacion.asientosDisponibles() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La programación no tiene asientos disponibles: " + idProg);
        }
        return programacion;
    }
}
