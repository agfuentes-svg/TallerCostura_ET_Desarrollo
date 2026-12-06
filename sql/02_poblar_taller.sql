SET NAMES utf8mb4;
USE tallerjovanna;

INSERT INTO cliente(rut, nombre_completo, telefono, tipo_cliente) VALUES
    ('10234567-3', 'Carolina Muñoz Pérez',        '911111111', 'Particular'),
    ('11345678-7', 'Uniformes del Sur SpA',       '922222222', 'Empresa'),
    ('12456789-0', 'Colegio Los Aromos',          '933333333', 'Colegio'),
    ('13567891-0', 'Ignacio Vera Contreras',      '944444444', 'Particular');

INSERT INTO encargo(numero_orden, tipo, descripcion_prenda, cantidad_prendas, plazo_dias, estado, cliente_rut,
                    tipo_arreglo, nivel_dificultad) VALUES
    ('OT-0001', 'Arreglo', 'Ruedo de pantalón de vestir',  2,  3, 'Ingresado',  '10234567-3', 'Ruedo', 1),
    ('OT-0002', 'Arreglo', 'Cambio de cierre de chaqueta', 1,  5, 'En costura', '10234567-3', 'Cierre', 2),
    ('OT-0008', 'Arreglo', 'Ajuste de talla de blazer',    1,  4, 'Entregado',  '13567891-0', 'Ajuste de talla', 3);

INSERT INTO encargo(numero_orden, tipo, descripcion_prenda, cantidad_prendas, plazo_dias, estado, cliente_rut,
                    horas_estimadas, tipo_tela) VALUES
    ('OT-0003', 'Confeccion', 'Vestido de fiesta',    1, 20, 'En costura', '10234567-3', 18, 'Seda'),
    ('OT-0006', 'Confeccion', 'Delantales escolares', 15, 30, 'En costura', '12456789-0', 30, 'Algodón');

INSERT INTO encargo(numero_orden, tipo, descripcion_prenda, cantidad_prendas, plazo_dias, estado, cliente_rut,
                    colores_hilo, ancho_cm) VALUES
    ('OT-0004', 'Bordado', 'Logo en polerones de equipo', 12, 10, 'Ingresado', '11345678-7', 3, 10),
    ('OT-0005', 'Bordado', 'Nombre en delantales',        20,  7, 'Listo',     '11345678-7', 2, 12),
    ('OT-0007', 'Bordado', 'Insignia en chaquetas',       30, 15, 'Ingresado', '12456789-0', 5,  8);