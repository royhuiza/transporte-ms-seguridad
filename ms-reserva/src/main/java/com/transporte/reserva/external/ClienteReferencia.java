package com.transporte.reserva.external;

public record ClienteReferencia(
        String codCli,
        String nombres,
        String apellidos,
        String documento,
        boolean activo
) {
}
