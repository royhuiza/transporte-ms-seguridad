package com.transporte.reserva.reserva;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalTime;

public record ReservaCreateRequest(
        @NotBlank(message = "El número de reserva es obligatorio")
        @Size(min = 8, max = 8, message = "El número de reserva debe tener 8 caracteres")
        @Pattern(regexp = "^[A-Za-z0-9]{8}$", message = "El número de reserva solo debe contener letras y números")
        String nroReser,

        @NotNull(message = "La fecha de reserva es obligatoria")
        @FutureOrPresent(message = "La fecha de reserva no puede ser pasada")
        LocalDate fechaReser,

        @NotNull(message = "La hora de reserva es obligatoria")
        LocalTime horaReser,

        @NotBlank(message = "El código del cliente es obligatorio")
        @Size(min = 5, max = 5, message = "El código del cliente debe tener 5 caracteres")
        @Pattern(regexp = "^[A-Za-z0-9]{5}$", message = "El código del cliente solo debe contener letras y números")
        String codCli,

        @NotNull(message = "El id de programación es obligatorio")
        @Positive(message = "El id de programación debe ser positivo")
        Integer idProg,

        @NotBlank(message = "El código de destino es obligatorio")
        @Size(min = 4, max = 4, message = "El código de destino debe tener 4 caracteres")
        @Pattern(regexp = "^[A-Za-z0-9]{4}$", message = "El código de destino solo debe contener letras y números")
        String codDest
) {
}
