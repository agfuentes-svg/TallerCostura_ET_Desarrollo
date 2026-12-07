package org.agustinfuentes.tallercosturajovanna_et.model;

import java.util.List;

public abstract class Encargo {
    public static final List<String> ESTADOS = List.of("Ingresado", "En costura", "Listo", "Entregado");

    private final String numeroOrden;
    private String descripcionPrenda;
    private int cantidadPrendas;
    private int plazoDias;
    private String estado = ESTADOS.get(0);
    private Cliente cliente;

    public Encargo(String numeroOrden, String descripcionPrenda, int cantidadPrendas, int plazoDias, Cliente cliente) {
        this.numeroOrden = numeroOrden;
        setDescripcionPrenda(descripcionPrenda);
        setCantidadPrendas(cantidadPrendas);
        setPlazoDias(plazoDias);
        setCliente(cliente);
    }

    public abstract double calcularPrecio();

    public abstract String getTipo();

    public static String validarNumeroOrden(String numeroOrden){
        String limpio = numeroOrden==null?"":numeroOrden.trim().toUpperCase();
        if (!limpio.matches("OT-\\d{4}")){
            throw new IllegalArgumentException("Numero de orden: Debe tener el formato específico (OT-XXXX).");
        }return limpio;
    }

    public String getNumeroOrden() {
        return numeroOrden;
    }

    public String getDescripcionPrenda() {
        return descripcionPrenda;
    }

    public void setDescripcionPrenda(String descripcionPrenda) {
        if (descripcionPrenda==null || descripcionPrenda.trim().isEmpty()){
            throw new IllegalArgumentException("Descripción prensa: No puede estar vacía.");
        }
        this.descripcionPrenda = descripcionPrenda;
    }

    public int getCantidadPrendas() {
        return cantidadPrendas;
    }

    public void setCantidadPrendas(int cantidadPrendas) {
        if (cantidadPrendas < 1 || cantidadPrendas > 50){
            throw new IllegalArgumentException("Cantidad prendas: Debe ser un número entero entre 1 y 50.");
        }
        this.cantidadPrendas = cantidadPrendas;
    }

    public int getPlazoDias() {
        return plazoDias;
    }

    public void setPlazoDias(int plazoDias) {
        if (plazoDias < 1 || plazoDias > 45){
            throw new IllegalArgumentException("Plazo días: debe ser un número entero entre 1 y 45.");
        }
        this.plazoDias = plazoDias;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || !ESTADOS.contains(estado)){
            throw new IllegalArgumentException("Estado: Debe ser Ingresado, En costura, Listo o Entregado");
        }
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null){
            throw new IllegalArgumentException("Cliente: debe seleccionar un cliente registrado o registrar uno nuevo.");
        }
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return numeroOrden + " (" + getTipo() + ")";
    }
}
