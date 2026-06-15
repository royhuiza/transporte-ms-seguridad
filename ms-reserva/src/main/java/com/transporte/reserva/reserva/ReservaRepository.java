package com.transporte.reserva.reserva;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, String> {

    List<Reserva> findByCodCliOrderByFechaReserDescHoraReserDesc(String codCli);

    List<Reserva> findByIdProgOrderByFechaReserDescHoraReserDesc(Integer idProg);

    List<Reserva> findByCodDestOrderByFechaReserDescHoraReserDesc(String codDest);

    boolean existsByCodCliAndIdProgAndFechaReserAndHoraReser(String codCli,
                                                             Integer idProg,
                                                             LocalDate fechaReser,
                                                             LocalTime horaReser);

    @Query("""
            select count(r) > 0
            from Reserva r
            where r.codCli = :codCli
              and r.idProg = :idProg
              and r.fechaReser = :fechaReser
              and r.horaReser = :horaReser
              and r.nroReser <> :nroReser
            """)
    boolean existsDuplicatedForUpdate(@Param("nroReser") String nroReser,
                                      @Param("codCli") String codCli,
                                      @Param("idProg") Integer idProg,
                                      @Param("fechaReser") LocalDate fechaReser,
                                      @Param("horaReser") LocalTime horaReser);
}
