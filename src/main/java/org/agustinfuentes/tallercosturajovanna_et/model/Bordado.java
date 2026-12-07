package org.agustinfuentes.tallercosturajovanna_et.model;

public class Bordado extends Encargo{
    private static final double PRECIO_POR_COLOR = 2000;
    private static final double PRECIO_POR_CM = 300;

    private int coloresHilo;
    private int anchoCm;

    public Bordado(String numeroOrden, String descripcionPrenda, int cantidadPrendas, int plazoDias,
                   Cliente cliente, int coloresHilo, int anchoCm) {
        super(numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, cliente);
        setColoresHilo(coloresHilo);
        setAnchoCm(anchoCm);
    }

    @Override
    public double calcularPrecio() {
        return getCantidadPrendas() * (PRECIO_POR_COLOR * coloresHilo + PRECIO_POR_CM * anchoCm);
    }

    @Override
    public String getTipo() {
        return "Bordado";
    }

    public int getColoresHilo() {
        return coloresHilo;
    }

    public void setColoresHilo(int coloresHilo) {
        if (coloresHilo < 1 || coloresHilo > 12) {
            throw new IllegalArgumentException("Colores de hilo: debe ser un número entero entre 1 y 12.");
        }
        this.coloresHilo = coloresHilo;
    }

    public int getAnchoCm() {
        return anchoCm;
    }

    public void setAnchoCm(int anchoCm) {
        if (anchoCm < 2 || anchoCm > 40) {
            throw new IllegalArgumentException("Ancho del diseño: debe ser un número entero de cm entre 2 y 40.");
        }
        this.anchoCm = anchoCm;
    }
}
