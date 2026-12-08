package org.agustinfuentes.tallercosturajovanna_et.model;

import java.util.List;

public class Cliente {
    public static final List<String> TIPOS_CLIENTE = List.of("Particular", "Empresa", "Colegio");

    private int id;
    private final String rut;
    private String nombreCompleto;
    private String telefono;
    private String tipoCliente;

    public Cliente(String rut, String nombreCompleto, String telefono, String tipoCliente) {
        this.rut = validarRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        setTipoCliente(tipoCliente);
    }

    public static String validarRut(String rut){
        String limpio = rut == null?"":rut.trim().toUpperCase();
        if (!limpio.matches("\\d{7,8}-[\\dK]")){
            throw new IllegalArgumentException("RUT: Debe tener el formato 12345678-9 (sin puntos ni guión).");
        }return limpio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()){
            throw new IllegalArgumentException("Nombre completo: No puede estar vacío.");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        String limpio = telefono == null?"":telefono.trim();
        if (!limpio.matches("\\d{9}")){
            throw new IllegalArgumentException("Teléfono: Debe tener exactamente 9 dígitos.");
        }
        this.telefono = limpio;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        if (tipoCliente==null || !TIPOS_CLIENTE.contains(tipoCliente)){
            throw new IllegalArgumentException("Tipo cliente: debe ser Particular, Empresa o Colegio.");
        }
        this.tipoCliente = tipoCliente;
    }

    @Override
    public String toString() {
        return nombreCompleto + " (" + rut + ")";
    }
}
