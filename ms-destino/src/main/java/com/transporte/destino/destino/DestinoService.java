package com.transporte.destino.destino;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@Service
public class DestinoService {

    private final Map<String, DestinoResponse> destinos = Map.of(
            "D001", new DestinoResponse("D001", "Tacna", "Lima", "Terminal Plaza Norte", true),
            "D002", new DestinoResponse("D002", "Tacna", "Arequipa", "Terminal Terrestre Arequipa", true),
            "D003", new DestinoResponse("D003", "Tacna", "Cusco", "Terminal Terrestre Cusco", true),
            "D004", new DestinoResponse("D004", "Tacna", "Moquegua", "Terminal Moquegua", true),
            "D005", new DestinoResponse("D005", "Tacna", "Puno", "Terminal Puno", false)
    );

    public DestinoResponse validar(String codDest) {
        String codigo = normalizar(codDest);
        DestinoResponse destino = destinos.get(codigo);
        if (destino == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el destino con código: " + codigo);
        }
        if (!destino.activo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El destino está inactivo: " + codigo);
        }
        return destino;
    }

    private String normalizar(String value) {
        return value == null ? null : value.trim().toUpperCase();
    }
}
