SET NAMES utf8mb4;
USE tallerjovanna;

CREATE TABLE IF NOT EXISTS arreglo(
    id                  INT             NOT NULL AUTO_INCREMENT,
    numeroOrden        CHAR(7)         NOT NULL,
    descripcionPrenda  VARCHAR(100)    NOT NULL,
    cantidadPrendas    INT             NOT NULL,
    plazoDias          INT             NOT NULL,
    estado              VARCHAR(12)     NOT NULL DEFAULT 'Ingresado',

    tipoArreglo        VARCHAR(15)     NOT NULL,
    nivelDificultad    INT             NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT chk_arr_orden   CHECK (numeroOrden REGEXP '^OT-[0-9]{4}$'),
    CONSTRAINT chk_arr_desc    CHECK (CHAR_LENGTH(TRIM(descripcionPrenda)) > 0),
    CONSTRAINT chk_arr_cant    CHECK (cantidadPrendas BETWEEN 1 AND 50),
    CONSTRAINT chk_arr_plazo   CHECK (plazoDias BETWEEN 1 AND 45),
    CONSTRAINT chk_arr_estado  CHECK (estado IN ('Ingresado', 'En costura', 'Listo', 'Entregado')),
    CONSTRAINT chk_arr_tarreg  CHECK (tipoArreglo IN ('Ruedo', 'Cierre', 'Ajuste de talla', 'Parche')),
    CONSTRAINT chk_arr_dific   CHECK (nivelDificultad BETWEEN 1 AND 3)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS confeccion_medida(
    id                  INT             NOT NULL AUTO_INCREMENT,
    numeroOrden        CHAR(7)         NOT NULL,
    descripcionPrenda  VARCHAR(100)    NOT NULL,
    cantidadPrendas    INT             NOT NULL,
    plazoDias          INT             NOT NULL,
    estado              VARCHAR(12)     NOT NULL DEFAULT 'Ingresado',

    horasEstimadas     INT             NOT NULL,
    tipoTela           VARCHAR(10)     NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT chk_conf_orden   CHECK (numeroOrden REGEXP '^OT-[0-9]{4}$'),
    CONSTRAINT chk_conf_desc    CHECK (CHAR_LENGTH(TRIM(descripcionPrenda)) > 0),
    CONSTRAINT chk_conf_cant    CHECK (cantidadPrendas BETWEEN 1 AND 50),
    CONSTRAINT chk_conf_plazo   CHECK (plazoDias BETWEEN 1 AND 45),
    CONSTRAINT chk_conf_estado  CHECK (estado IN ('Ingresado', 'En costura', 'Listo', 'Entregado')),
    CONSTRAINT chk_conf_horas   CHECK (horasEstimadas BETWEEN 2 AND 40),
    CONSTRAINT chk_conf_tela    CHECK (tipoTela IN ('Algodón', 'Lino', 'Seda', 'Lana'))
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS bordado(
    id                  INT             NOT NULL AUTO_INCREMENT,
    numeroOrden        CHAR(7)         NOT NULL,
    descripcionPrenda  VARCHAR(100)    NOT NULL,
    cantidadPrendas    INT             NOT NULL,
    plazoDias          INT             NOT NULL,
    estado              VARCHAR(12)     NOT NULL DEFAULT 'Ingresado',

    coloresHilo        INT             NOT NULL,
    anchoCm            INT             NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT chk_bor_orden   CHECK (numeroOrden REGEXP '^OT-[0-9]{4}$'),
    CONSTRAINT chk_bor_desc    CHECK (CHAR_LENGTH(TRIM(descripcionPrenda)) > 0),
    CONSTRAINT chk_bor_cant    CHECK (cantidadPrendas BETWEEN 1 AND 50),
    CONSTRAINT chk_bor_plazo   CHECK (plazoDias BETWEEN 1 AND 45),
    CONSTRAINT chk_bor_estado  CHECK (estado IN ('Ingresado', 'En costura', 'Listo', 'Entregado')),
    CONSTRAINT chk_bor_colores CHECK (coloresHilo BETWEEN 1 AND 12),
    CONSTRAINT chk_bor_ancho   CHECK (anchoCm BETWEEN 2 AND 40)
) ENGINE = InnoDB;

REVOKE ALL PRIVILEGES ON tallerjovanna.* FROM 'taller_app'@'%';
GRANT SELECT, INSERT, UPDATE, DELETE ON tallerjovanna.* TO 'taller_app'@'%';