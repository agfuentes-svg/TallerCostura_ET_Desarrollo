SET NAMES utf8mb4;
USE tallerjovanna;

INSERT INTO arreglo(numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, estado,
                    tipoArreglo, nivelDificultad) VALUES
    ('OT-0001', 'Ruedo de pantalón de vestir',  2,  3, 'Ingresado', 'Ruedo', 1),
    ('OT-0002', 'Cambio de cierre de chaqueta', 1,  5, 'En costura', 'Cierre', 2),
    ('OT-0008', 'Ajuste de talla de blazer',    1,  4, 'Entregado', 'Ajuste de talla', 3);

INSERT INTO confeccion_medida(numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, estado,
                    horasEstimadas, tipoTela) VALUES
    ('OT-0003', 'Vestido de fiesta',    1, 20, 'En costura', 18, 'Seda'),
    ('OT-0006', 'Delantales escolares', 15, 30, 'En costura', 30, 'Algodón');

INSERT INTO bordado(numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, estado,
                    coloresHilo, anchoCm) VALUES
    ('OT-0004', 'Logo en polerones de equipo', 12, 10, 'Ingresado', 3, 10),
    ('OT-0005', 'Nombre en delantales',        20,  7, 'Listo',     2, 12),
    ('OT-0007', 'Insignia en chaquetas',       30, 15, 'Ingresado', 5,  8);