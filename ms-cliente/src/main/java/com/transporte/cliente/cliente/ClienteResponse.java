package com.transporte.cliente.cliente;

public record ClienteResponse(
        String codCli,
        String nombres,
        String apellidos,
        String documento,
        boolean activo
) {
}
