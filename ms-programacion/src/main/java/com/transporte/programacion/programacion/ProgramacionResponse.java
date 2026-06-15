package com.transporte.programacion.programacion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record ProgramacionResponse(
        Integer idProg,
        String codBus,
        LocalDate fechaSalida,
        LocalTime horaSalida,
        String origen,
        String destino,
        BigDecimal precio,
        Integer asientosDisponibles,
        String estado
) {
}
