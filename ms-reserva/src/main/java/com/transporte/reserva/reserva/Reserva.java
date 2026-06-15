package com.transporte.reserva.reserva;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

@Entity
@Table(name = "reserva", indexes = {
        @Index(name = "idx_reserva_fecha_cliente", columnList = "fecha_reser,cod_cli"),
        @Index(name = "idx_reserva_programacion_destino", columnList = "id_prog,cod_dest")
})
public class Reserva {

    @Id
    @Column(name = "nro_reser", nullable = false, length = 8, columnDefinition = "CHAR(8)")
    private String nroReser;

    @Column(name = "fecha_reser", nullable = false)
    private LocalDate fechaReser;

    @Column(name = "hora_reser", nullable = false)
    private LocalTime horaReser;

    @Column(name = "cod_cli", nullable = false, length = 5, columnDefinition = "CHAR(5)")
    private String codCli;

    @Column(name = "id_prog", nullable = false)
    private Integer idProg;

    @Column(name = "cod_dest", nullable = false, length = 4, columnDefinition = "CHAR(4)")
    private String codDest;

    public Reserva() {
    }

    public Reserva(String nroReser, LocalDate fechaReser, LocalTime horaReser, String codCli, Integer idProg, String codDest) {
        this.nroReser = nroReser;
        this.fechaReser = fechaReser;
        this.horaReser = horaReser;
        this.codCli = codCli;
        this.idProg = idProg;
        this.codDest = codDest;
    }

    public String getNroReser() {
        return nroReser;
    }

    public void setNroReser(String nroReser) {
        this.nroReser = nroReser;
    }

    public LocalDate getFechaReser() {
        return fechaReser;
    }

    public void setFechaReser(LocalDate fechaReser) {
        this.fechaReser = fechaReser;
    }

    public LocalTime getHoraReser() {
        return horaReser;
    }

    public void setHoraReser(LocalTime horaReser) {
        this.horaReser = horaReser;
    }

    public String getCodCli() {
        return codCli;
    }

    public void setCodCli(String codCli) {
        this.codCli = codCli;
    }

    public Integer getIdProg() {
        return idProg;
    }

    public void setIdProg(Integer idProg) {
        this.idProg = idProg;
    }

    public String getCodDest() {
        return codDest;
    }

    public void setCodDest(String codDest) {
        this.codDest = codDest;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reserva reserva)) return false;
        return Objects.equals(nroReser, reserva.nroReser);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nroReser);
    }
}
