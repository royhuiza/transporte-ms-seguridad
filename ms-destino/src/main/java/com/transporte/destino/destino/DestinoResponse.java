package com.transporte.destino.destino;

public record DestinoResponse(
        String codDest,
        String ciudadOrigen,
        String ciudadDestino,
        String terminalDestino,
        boolean activo
) {
}
