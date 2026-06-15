package com.transporte.reserva.reserva;

import com.transporte.reserva.exception.NegocioException;
import com.transporte.reserva.exception.RecursoNoEncontradoException;
import com.transporte.reserva.external.ClienteClient;
import com.transporte.reserva.external.ClienteReferencia;
import com.transporte.reserva.external.DestinoClient;
import com.transporte.reserva.external.DestinoReferencia;
import com.transporte.reserva.external.ProgramacionClient;
import com.transporte.reserva.external.ProgramacionReferencia;
import feign.FeignException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final ClienteClient clienteClient;
    private final ProgramacionClient programacionClient;
    private final DestinoClient destinoClient;

    public ReservaService(ReservaRepository reservaRepository,
                          ClienteClient clienteClient,
                          ProgramacionClient programacionClient,
                          DestinoClient destinoClient) {
        this.reservaRepository = reservaRepository;
        this.clienteClient = clienteClient;
        this.programacionClient = programacionClient;
        this.destinoClient = destinoClient;
    }

    @Transactional(readOnly = true)
    public List<ReservaResponse> listar() {
        return reservaRepository.findAll()
                .stream()
                .map(ReservaResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public ReservaResponse obtenerPorNro(String nroReser) {
        return reservaRepository.findById(nroReser)
                .map(ReservaResponse::fromEntity)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la reserva con número: " + nroReser));
    }

    @Transactional(readOnly = true)
    public ReservaDetalleResponse obtenerDetallePorNro(String nroReser) {
        Reserva reserva = reservaRepository.findById(normalizar(nroReser))
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la reserva con número: " + nroReser));

        ClienteReferencia cliente = consultarCliente(reserva.getCodCli());
        ProgramacionReferencia programacion = consultarProgramacion(reserva.getIdProg());
        DestinoReferencia destino = consultarDestino(reserva.getCodDest());

        return new ReservaDetalleResponse(
                ReservaResponse.fromEntity(reserva),
                cliente,
                programacion,
                destino
        );
    }

    @Transactional(readOnly = true)
    public List<ReservaResponse> listarPorCliente(String codCli) {
        return reservaRepository.findByCodCliOrderByFechaReserDescHoraReserDesc(codCli)
                .stream()
                .map(ReservaResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ReservaResponse> listarPorProgramacion(Integer idProg) {
        return reservaRepository.findByIdProgOrderByFechaReserDescHoraReserDesc(idProg)
                .stream()
                .map(ReservaResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ReservaResponse> listarPorDestino(String codDest) {
        return reservaRepository.findByCodDestOrderByFechaReserDescHoraReserDesc(codDest)
                .stream()
                .map(ReservaResponse::fromEntity)
                .toList();
    }

    @Transactional
    public ReservaResponse crear(ReservaCreateRequest request) {
        String nroReser = normalizar(request.nroReser());
        String codCli = normalizar(request.codCli());
        String codDest = normalizar(request.codDest());

        if (reservaRepository.existsById(nroReser)) {
            throw new NegocioException("Ya existe una reserva con el número: " + nroReser);
        }

        validarReferencias(codCli, request.idProg(), codDest);
        validarDuplicadoClienteProgramacion(codCli, request.idProg(), request.fechaReser(), request.horaReser());

        Reserva reserva = new Reserva(
                nroReser,
                request.fechaReser(),
                request.horaReser(),
                codCli,
                request.idProg(),
                codDest
        );

        return ReservaResponse.fromEntity(reservaRepository.save(reserva));
    }

    @Transactional
    public ReservaResponse actualizar(String nroReser, ReservaUpdateRequest request) {
        String nroNormalizado = normalizar(nroReser);
        Reserva reserva = reservaRepository.findById(nroNormalizado)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la reserva con número: " + nroNormalizado));

        String codCli = normalizar(request.codCli());
        String codDest = normalizar(request.codDest());

        validarReferencias(codCli, request.idProg(), codDest);

        boolean duplicada = reservaRepository.existsDuplicatedForUpdate(
                nroNormalizado,
                codCli,
                request.idProg(),
                request.fechaReser(),
                request.horaReser()
        );
        if (duplicada) {
            throw new NegocioException("El cliente ya tiene una reserva para esa programación, fecha y hora");
        }

        reserva.setFechaReser(request.fechaReser());
        reserva.setHoraReser(request.horaReser());
        reserva.setCodCli(codCli);
        reserva.setIdProg(request.idProg());
        reserva.setCodDest(codDest);

        return ReservaResponse.fromEntity(reservaRepository.save(reserva));
    }

    @Transactional
    public void eliminar(String nroReser) {
        String nroNormalizado = normalizar(nroReser);
        if (!reservaRepository.existsById(nroNormalizado)) {
            throw new RecursoNoEncontradoException("No existe la reserva con número: " + nroNormalizado);
        }
        reservaRepository.deleteById(nroNormalizado);
    }

    private void validarReferencias(String codCli, Integer idProg, String codDest) {
        consultarCliente(codCli);
        consultarProgramacion(idProg);
        consultarDestino(codDest);
    }

    private ClienteReferencia consultarCliente(String codCli) {
        try {
            return clienteClient.validar(codCli);
        } catch (FeignException e) {
            manejarErrorFeign("cliente", codCli, e);
            return null;
        }
    }

    private ProgramacionReferencia consultarProgramacion(Integer idProg) {
        try {
            return programacionClient.validar(idProg);
        } catch (FeignException e) {
            manejarErrorFeign("programación", String.valueOf(idProg), e);
            return null;
        }
    }

    private DestinoReferencia consultarDestino(String codDest) {
        try {
            return destinoClient.validar(codDest);
        } catch (FeignException e) {
            manejarErrorFeign("destino", codDest, e);
            return null;
        }
    }

    private void manejarErrorFeign(String recurso, String codigo, FeignException e) {
        if (e.status() == 404) {
            throw new RecursoNoEncontradoException("No existe el " + recurso + " con código/ID: " + codigo);
        }
        if (e.status() == 400) {
            throw new NegocioException("El " + recurso + " no está disponible o está inactivo: " + codigo);
        }
        if (e.status() == 401 || e.status() == 403) {
            throw new NegocioException("No se pudo validar " + recurso + " por seguridad. Verifica el token JWT.");
        }
        throw new NegocioException("No se pudo validar " + recurso + " en su microservicio. Detalle HTTP: " + e.status());
    }

    private void validarDuplicadoClienteProgramacion(String codCli, Integer idProg,
                                                     java.time.LocalDate fechaReser,
                                                     java.time.LocalTime horaReser) {
        boolean existe = reservaRepository.existsByCodCliAndIdProgAndFechaReserAndHoraReser(
                codCli, idProg, fechaReser, horaReser
        );
        if (existe) {
            throw new NegocioException("El cliente ya tiene una reserva para esa programación, fecha y hora");
        }
    }

    private String normalizar(String value) {
        return value == null ? null : value.trim().toUpperCase();
    }
}
