INSERT INTO reserva (nro_reser, fecha_reser, hora_reser, cod_cli, id_prog, cod_dest)
VALUES
    ('R0000001', CURRENT_DATE + INTERVAL '1 day', TIME '08:00:00', 'C0001', 101, 'D001'),
    ('R0000002', CURRENT_DATE + INTERVAL '2 day', TIME '10:30:00', 'C0002', 102, 'D002'),
    ('R0000003', CURRENT_DATE + INTERVAL '3 day', TIME '15:00:00', 'C0003', 103, 'D003')
ON CONFLICT (nro_reser) DO NOTHING;
