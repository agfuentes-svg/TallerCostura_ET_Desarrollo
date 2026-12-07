package org.agustinfuentes.tallercosturajovanna_et.model;

import java.util.List;

public class ConfeccionMedida extends Encargo implements RequierePrueba{
    public static final List<String> TELAS = List.of("Algodón", "Lino", "Lana", "Seda");

    private static final double PRECIO_BASE_PRENDA = 9000;

    private int horasEstimadas;
    private String tipoTela;

    public ConfeccionMedida(String numeroOrden, String descripcionPrenda, int cantidadPrendas, int plazoDias,
                            Cliente cliente, int horasEstimadas, String tipoTela) {
        super(numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, cliente);
        setHorasEstimadas(horasEstimadas);
        setTipoTela(tipoTela);
    }

    private double costoTela() {
        return switch (tipoTela) {
            case "Algodón" -> 8000;
            case "Lino" -> 12000;
            case "Lana" -> 18000;
            default -> 25000;           // "Seda": setTipoTela ya garantiza que no hay otra opción
        };
    }

    @Override
    public double calcularPrecio() {
        return getCantidadPrendas() * (PRECIO_BASE_PRENDA + costoTela());
    }

    @Override
    public int cantidadPruebas() {
        return "Seda".equals(tipoTela) ? 3 : 2;
    }

    @Override
    public String getTipo() {
        return "Confección a medida";
    }

    public int getHorasEstimadas() {
        return horasEstimadas;
    }

    public void setHorasEstimadas(int horasEstimadas) {
        if (horasEstimadas < 2 || horasEstimadas > 40) {
            throw new IllegalArgumentException("Horas estimadas: debe ser un número entero entre 2 y 40.");
        }
        this.horasEstimadas = horasEstimadas;
    }

    public String getTipoTela() {
        return tipoTela;
    }

    public void setTipoTela(String tipoTela) {
        if (tipoTela == null || !TELAS.contains(tipoTela)) {
            throw new IllegalArgumentException(
                    "Tipo de tela: debe elegir una de estas opciones: Algodón, Lino, Lana o Seda");
        }
        this.tipoTela = tipoTela;
    }
}
