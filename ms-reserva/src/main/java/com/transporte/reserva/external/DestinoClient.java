package com.transporte.reserva.external;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-destino", path = "/api/destinos")
public interface DestinoClient {

    @GetMapping("/{codDest}/validar")
    DestinoReferencia validar(@PathVariable("codDest") String codDest);
}
