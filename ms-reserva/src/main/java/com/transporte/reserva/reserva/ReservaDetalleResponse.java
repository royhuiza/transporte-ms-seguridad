package com.transporte.reserva.reserva;

import com.transporte.reserva.external.ClienteReferencia;
import com.transporte.reserva.external.DestinoReferencia;
import com.transporte.reserva.external.ProgramacionReferencia;

public record ReservaDetalleResponse(
        ReservaResponse reserva,
        ClienteReferencia cliente,
        ProgramacionReferencia programacion,
        DestinoReferencia destino
) {
}
