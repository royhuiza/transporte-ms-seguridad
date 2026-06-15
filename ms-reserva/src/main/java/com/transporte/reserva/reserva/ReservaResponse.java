package com.transporte.reserva.reserva;

import java.time.LocalDate;
import java.time.LocalTime;

public record ReservaResponse(
        String nroReser,
        LocalDate fechaReser,
        LocalTime horaReser,
        String codCli,
        Integer idProg,
        String codDest
) {
    public static ReservaResponse fromEntity(Reserva reserva) {
        return new ReservaResponse(
                reserva.getNroReser(),
                reserva.getFechaReser(),
                reserva.getHoraReser(),
                reserva.getCodCli(),
                reserva.getIdProg(),
                reserva.getCodDest()
        );
    }
}
