package com.transporte.reserva.external;

public record DestinoReferencia(
        String codDest,
        String ciudadOrigen,
        String ciudadDestino,
        String terminalDestino,
        boolean activo
) {
}
