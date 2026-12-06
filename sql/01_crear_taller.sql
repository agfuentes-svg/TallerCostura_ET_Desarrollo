SET NAMES utf8mb4;
USE tallerjovanna;

CREATE TABLE IF NOT EXISTS cliente(
    rut             VARCHAR(10)     NOT NULL,
    nombre_completo VARCHAR(120)    NOT NULL,
    telefono        CHAR(9)         NOT NULL,
    tipo_cliente    VARCHAR(10)     NOT NULL,
    PRIMARY KEY (rut),
    CONSTRAINT chk_cli_rut      CHECK (rut REGEXP '^[0-9]{7,8}-[0-9K]$'),
    CONSTRAINT chk_cli_nombre   CHECK (CHAR_LENGTH(TRIM(nombre_completo)) > 0),
    CONSTRAINT chk_cli_telefono CHECK (telefono REGEXP '^[0-9]{9}$'),
    CONSTRAINT chk_cli_tipo     CHECK (tipo_cliente IN ('Particular', 'Empresa', 'Colegio'))
)ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS arreglo(
    numero_orden        CHAR(7)         NOT NULL,
    descripcion_prenda  VARCHAR(100)    NOT NULL,
    cantidad_prendas    INT             NOT NULL,
    plazo_dias          INT             NOT NULL,
    estado              VARCHAR(12)     NOT NULL DEFAULT 'Ingresado',
    cliente_rut         VARCHAR(10)     NOT NULL,

    tipo_arreglo        VARCHAR(15)     NOT NULL,
    nivel_dificultad    INT             NOT NULL,
    PRIMARY KEY (numero_orden),
    CONSTRAINT fk_arr_cliente FOREIGN KEY (cliente_rut) REFERENCES cliente(rut),
    CONSTRAINT chk_arr_orden   CHECK (numero_orden REGEXP '^OT-[0-9]{4}$'),
    CONSTRAINT chk_arr_desc    CHECK (CHAR_LENGTH(TRIM(descripcion_prenda)) > 0),
    CONSTRAINT chk_arr_cant    CHECK (cantidad_prendas BETWEEN 1 AND 50),
    CONSTRAINT chk_arr_plazo   CHECK (plazo_dias BETWEEN 1 AND 45),
    CONSTRAINT chk_arr_estado  CHECK (estado IN ('Ingresado', 'En costura', 'Listo', 'Entregado')),
    CONSTRAINT chk_arr_tarreg  CHECK (tipo_arreglo IN ('Ruedo', 'Cierre', 'Ajuste de talla', 'Parche')),
    CONSTRAINT chk_arr_dific   CHECK (nivel_dificultad BETWEEN 1 AND 3)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS confeccion_medida(
    numero_orden        CHAR(7)         NOT NULL,
    descripcion_prenda  VARCHAR(100)    NOT NULL,
    cantidad_prendas    INT             NOT NULL,
    plazo_dias          INT             NOT NULL,
    estado              VARCHAR(12)     NOT NULL DEFAULT 'Ingresado',
    cliente_rut         VARCHAR(10)     NOT NULL,

    horas_estimadas     INT             NOT NULL,
    tipo_tela           VARCHAR(10)     NOT NULL,
    PRIMARY KEY (numero_orden),
    CONSTRAINT fk_conf_cliente FOREIGN KEY (cliente_rut) REFERENCES cliente(rut),
    CONSTRAINT chk_conf_orden   CHECK (numero_orden REGEXP '^OT-[0-9]{4}$'),
    CONSTRAINT chk_conf_desc    CHECK (CHAR_LENGTH(TRIM(descripcion_prenda)) > 0),
    CONSTRAINT chk_conf_cant    CHECK (cantidad_prendas BETWEEN 1 AND 50),
    CONSTRAINT chk_conf_plazo   CHECK (plazo_dias BETWEEN 1 AND 45),
    CONSTRAINT chk_conf_estado  CHECK (estado IN ('Ingresado', 'En costura', 'Listo', 'Entregado')),
    CONSTRAINT chk_conf_horas   CHECK (horas_estimadas BETWEEN 2 AND 40),
    CONSTRAINT chk_conf_tela    CHECK (tipo_tela IN ('Algodón', 'Lino', 'Seda', 'Lana'))
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS bordado(
    numero_orden        CHAR(7)         NOT NULL,
    descripcion_prenda  VARCHAR(100)    NOT NULL,
    cantidad_prendas    INT             NOT NULL,
    plazo_dias          INT             NOT NULL,
    estado              VARCHAR(12)     NOT NULL DEFAULT 'Ingresado',
    cliente_rut         VARCHAR(10)     NOT NULL,

    colores_hilo        INT             NOT NULL,
    ancho_cm            INT             NOT NULL,
    PRIMARY KEY (numero_orden),
    CONSTRAINT fk_bor_cliente FOREIGN KEY (cliente_rut) REFERENCES cliente(rut),
    CONSTRAINT chk_bor_orden   CHECK (numero_orden REGEXP '^OT-[0-9]{4}$'),
    CONSTRAINT chk_bor_desc    CHECK (CHAR_LENGTH(TRIM(descripcion_prenda)) > 0),
    CONSTRAINT chk_bor_cant    CHECK (cantidad_prendas BETWEEN 1 AND 50),
    CONSTRAINT chk_bor_plazo   CHECK (plazo_dias BETWEEN 1 AND 45),
    CONSTRAINT chk_bor_estado  CHECK (estado IN ('Ingresado', 'En costura', 'Listo', 'Entregado')),
    CONSTRAINT chk_bor_colores CHECK (colores_hilo BETWEEN 1 AND 12),
    CONSTRAINT chk_bor_ancho   CHECK (ancho_cm BETWEEN 2 AND 40)
) ENGINE = InnoDB;

REVOKE ALL PRIVILEGES ON tallerjovanna.* FROM 'taller_app'@'%';
GRANT SELECT, INSERT, UPDATE, DELETE ON tallerjovanna.* TO 'taller_app'@'%';