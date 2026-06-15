package com.transporte.cliente.cliente;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@Service
public class ClienteService {

    private final Map<String, ClienteResponse> clientes = Map.of(
            "C0001", new ClienteResponse("C0001", "Ana María", "Torres Salazar", "75642310", true),
            "C0002", new ClienteResponse("C0002", "Luis Alberto", "Quispe Mamani", "70894512", true),
            "C0003", new ClienteResponse("C0003", "Rosa Elena", "Flores Huanca", "72500148", true),
            "C0004", new ClienteResponse("C0004", "Carlos Miguel", "Vargas Soto", "71234098", true),
            "C0005", new ClienteResponse("C0005", "María Fernanda", "Ramos Díaz", "74561230", false)
    );

    public ClienteResponse validar(String codCli) {
        String codigo = normalizar(codCli);
        ClienteResponse cliente = clientes.get(codigo);
        if (cliente == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el cliente con código: " + codigo);
        }
        if (!cliente.activo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El cliente está inactivo: " + codigo);
        }
        return cliente;
    }

    private String normalizar(String value) {
        return value == null ? null : value.trim().toUpperCase();
    }
}
