package org.agustinfuentes.tallercosturajovanna_et.model;

import java.util.List;

public class Arreglo extends Encargo implements RequierePrueba{
    public static final List<String> TIPOS_ARREGLO = List.of("Ruedo", "Cierre", "Ajuste de talla", "Parche");

    private static final double PRECIO_BASE_PRENDA = 3000;
    private static final double PRECIO_POR_NIVEL = 2500;
    private static final int NIVEL_CON_PRUEBA = 3;

    private String tipoArreglo;
    private int nivelDificultad;

    public Arreglo(String numeroOrden, String descripcionPrenda, int cantidadPrendas, int plazoDias,
                   Cliente cliente, String tipoArreglo, int nivelDificultad) {
        super(numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, cliente);
        setTipoArreglo(tipoArreglo);
        setNivelDificultad(nivelDificultad);
    }

    @Override
    public double calcularPrecio() {
        return getCantidadPrendas() * (PRECIO_BASE_PRENDA + PRECIO_POR_NIVEL * nivelDificultad);
    }

    @Override
    public int cantidadPruebas() {
        return nivelDificultad == NIVEL_CON_PRUEBA ? 1 : 0;
    }

    @Override
    public String getTipo() {
        return "Arreglo";
    }

    public String getTipoArreglo() {
        return tipoArreglo;
    }

    public void setTipoArreglo(String tipoArreglo) {
        if (tipoArreglo == null || !TIPOS_ARREGLO.contains(tipoArreglo)) {
            throw new IllegalArgumentException(
                    "Tipo de arreglo: debe elegir una de estas opciones: Ruedo, Cierre, Ajuste de talla o Parche");
        }
        this.tipoArreglo = tipoArreglo;
    }

    public int getNivelDificultad() {
        return nivelDificultad;
    }

    public void setNivelDificultad(int nivelDificultad) {
        if (nivelDificultad < 1 || nivelDificultad > 3) {
            throw new IllegalArgumentException("Nivel de dificultad: debe ser un número entero entre 1 y 3.");
        }
        this.nivelDificultad = nivelDificultad;
    }
}
