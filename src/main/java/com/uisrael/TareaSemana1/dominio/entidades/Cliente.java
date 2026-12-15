package com.uisrael.TareaSemana1.dominio.entidades;

public class Cliente {
    private final Long idCliente;
    private final String identificacion;
    private final String nombreRazon;
    private final String tipoCliente;
    private final String segmentoCompra;
    private final String telefono;
    private final String correo;
    private final String direccion;
    private final String zonaGeografica;

    public Cliente(Long idCliente, String identificacion, String nombreRazon, String tipoCliente,
                   String segmentoCompra, String telefono, String correo, String direccion, String zonaGeografica) {
        if (identificacion == null || identificacion.trim().isEmpty()) throw new IllegalArgumentException("La cedula/RUC es obligatoria");
        if (nombreRazon == null || nombreRazon.trim().isEmpty()) throw new IllegalArgumentException("El nombre o razon social es obligatorio");
        this.idCliente = idCliente;
        this.identificacion = identificacion;
        this.nombreRazon = nombreRazon;
        this.tipoCliente = tipoCliente;
        this.segmentoCompra = (segmentoCompra == null || segmentoCompra.isBlank()) ? "OCASIONAL" : segmentoCompra;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.zonaGeografica = zonaGeografica;
    }

    public Long getIdCliente() { return idCliente; }
    public String getIdentificacion() { return identificacion; }
    public String getNombreRazon() { return nombreRazon; }
    public String getTipoCliente() { return tipoCliente; }
    public String getSegmentoCompra() { return segmentoCompra; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getDireccion() { return direccion; }
    public String getZonaGeografica() { return zonaGeografica; }
}