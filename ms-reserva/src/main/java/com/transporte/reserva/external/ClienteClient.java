package com.transporte.reserva.external;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-cliente", path = "/api/clientes")
public interface ClienteClient {

    @GetMapping("/{codCli}/validar")
    ClienteReferencia validar(@PathVariable("codCli") String codCli);
}
