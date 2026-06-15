package com.transporte.reserva.external;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-programacion", path = "/api/programaciones")
public interface ProgramacionClient {

    @GetMapping("/{idProg}/validar")
    ProgramacionReferencia validar(@PathVariable("idProg") Integer idProg);
}
