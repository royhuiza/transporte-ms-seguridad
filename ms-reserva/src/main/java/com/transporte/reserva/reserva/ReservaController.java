package com.transporte.reserva.reserva;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','OPERADOR')")
    public List<ReservaResponse> listar() {
        return reservaService.listar();
    }

    @GetMapping("/{nroReser}")
    @PreAuthorize("hasAnyRole('ADMIN','OPERADOR','CLIENTE')")
    public ReservaResponse obtener(@PathVariable @Size(min = 8, max = 8) String nroReser) {
        return reservaService.obtenerPorNro(nroReser);
    }

    @GetMapping("/{nroReser}/detalle")
    @PreAuthorize("hasAnyRole('ADMIN','OPERADOR','CLIENTE')")
    public ReservaDetalleResponse obtenerDetalle(@PathVariable @Size(min = 8, max = 8) String nroReser) {
        return reservaService.obtenerDetallePorNro(nroReser);
    }

    @GetMapping("/cliente/{codCli}")
    @PreAuthorize("hasAnyRole('ADMIN','OPERADOR','CLIENTE')")
    public List<ReservaResponse> listarPorCliente(@PathVariable
                                                  @Size(min = 5, max = 5)
                                                  @Pattern(regexp = "^[A-Za-z0-9]{5}$") String codCli) {
        return reservaService.listarPorCliente(codCli.trim().toUpperCase());
    }

    @GetMapping("/programacion/{idProg}")
    @PreAuthorize("hasAnyRole('ADMIN','OPERADOR')")
    public List<ReservaResponse> listarPorProgramacion(@PathVariable @Positive Integer idProg) {
        return reservaService.listarPorProgramacion(idProg);
    }

    @GetMapping("/destino/{codDest}")
    @PreAuthorize("hasAnyRole('ADMIN','OPERADOR')")
    public List<ReservaResponse> listarPorDestino(@PathVariable
                                                  @Size(min = 4, max = 4)
                                                  @Pattern(regexp = "^[A-Za-z0-9]{4}$") String codDest) {
        return reservaService.listarPorDestino(codDest.trim().toUpperCase());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','OPERADOR','CLIENTE')")
    public ReservaResponse crear(@Valid @RequestBody ReservaCreateRequest request) {
        return reservaService.crear(request);
    }

    @PutMapping("/{nroReser}")
    @PreAuthorize("hasAnyRole('ADMIN','OPERADOR')")
    public ReservaResponse actualizar(@PathVariable @Size(min = 8, max = 8) String nroReser,
                                      @Valid @RequestBody ReservaUpdateRequest request) {
        return reservaService.actualizar(nroReser, request);
    }

    @DeleteMapping("/{nroReser}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    public void eliminar(@PathVariable @Size(min = 8, max = 8) String nroReser) {
        reservaService.eliminar(nroReser);
    }
}
