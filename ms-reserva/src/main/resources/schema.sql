CREATE TABLE IF NOT EXISTS reserva (
    nro_reser CHAR(8) PRIMARY KEY,
    fecha_reser DATE NOT NULL,
    hora_reser TIME NOT NULL,
    cod_cli CHAR(5) NOT NULL,
    id_prog INTEGER NOT NULL,
    cod_dest CHAR(4) NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_reserva_fecha_cliente ON reserva (fecha_reser, cod_cli);
CREATE INDEX IF NOT EXISTS idx_reserva_programacion_destino ON reserva (id_prog, cod_dest);
CREATE UNIQUE INDEX IF NOT EXISTS uk_reserva_cliente_programacion_fecha_hora
    ON reserva (cod_cli, id_prog, fecha_reser, hora_reser);
