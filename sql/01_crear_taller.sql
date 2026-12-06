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
)   ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS encargo(
    numero_orden        CHAR(7)         NOT NULL,
    tipo                VARCHAR(10)     NOT NULL,
    descripcion_prenda  VARCHAR(100)    NOT NULL,
    cantidad_prendas    INT             NOT NULL,
    plazo_dias          INT             NOT NULL,
    estado              VARCHAR(12)     NOT NULL DEFAULT 'Ingresado',
    cliente_rut         VARCHAR(10)     NOT NULL,

    tipo_arreglo        VARCHAR(15)     NULL,
    nivel_dificultad    INT             NULL,

    horas_estimadas     INT             NULL,
    tipo_tela           VARCHAR(10)     NULL,

    colores_hilo        INT             NULL,
    ancho_cm            INT             NULL,
    PRIMARY KEY (numero_orden),
    CONSTRAINT fk_encargo_cliente FOREIGN KEY (cliente_rut) REFERENCES cliente(rut),
    CONSTRAINT chk_enc_orden   CHECK (numero_orden REGEXP '^OT-[0-9]{4}$'),
    CONSTRAINT chk_enc_tipo    CHECK (tipo IN ('Arreglo', 'Confeccion', 'Bordado')),
    CONSTRAINT chk_enc_desc    CHECK (CHAR_LENGTH(TRIM(descripcion_prenda)) > 0),
    CONSTRAINT chk_enc_cant    CHECK (cantidad_prendas BETWEEN 1 AND 50),
    CONSTRAINT chk_enc_plazo   CHECK (plazo_dias BETWEEN 1 AND 45),
    CONSTRAINT chk_enc_estado  CHECK (estado IN ('Ingresado', 'En costura', 'Listo', 'Entregado')),
    CONSTRAINT chk_enc_tarreg  CHECK (tipo_arreglo IN ('Ruedo', 'Cierre', 'Ajuste de talla', 'Parche')),
    CONSTRAINT chk_enc_dific   CHECK (nivel_dificultad BETWEEN 1 AND 3),
    CONSTRAINT chk_enc_horas   CHECK (horas_estimadas BETWEEN 2 AND 40),
    CONSTRAINT chk_enc_tela    CHECK (tipo_tela IN ('Algodón', 'Lino', 'Seda', 'Lana')),
    CONSTRAINT chk_enc_colores CHECK (colores_hilo BETWEEN 1 AND 12),
    CONSTRAINT chk_enc_ancho   CHECK (ancho_cm BETWEEN 2 AND 40),

    CONSTRAINT chk_enc_propios CHECK (
        (tipo = 'Arreglo'       AND tipo_arreglo IS NOT NULL AND nivel_dificultad IS NOT NULL
                                AND horas_estimadas IS NULL AND tipo_tela IS NULL
                                AND colores_hilo IS NULL AND ancho_cm IS NULL)

        OR (tipo = 'Confeccion' AND horas_estimadas IS NOT NULL AND tipo_tela IS NOT NULL
                                AND tipo_arreglo IS NULL AND nivel_dificultad IS NULL
                                AND colores_hilo IS NULL AND ancho_cm IS NULL)

        OR (tipo = 'Bordado'    AND colores_hilo IS NOT NULL AND ancho_cm IS NOT NULL
                                AND tipo_arreglo IS NULL AND nivel_dificultad IS NULL
                                AND horas_estimadas IS NULL AND tipo_tela IS NULL))
) ENGINE = InnoDB;

REVOKE ALL PRIVILEGES ON tallerjovanna.* FROM 'taller_app'@'%';
GRANT SELECT, INSERT, UPDATE, DELETE ON tallerjovanna.* TO 'taller_app'@'%';