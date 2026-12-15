package com.uisrael.TareaSemana1.dominio.entidades;

import java.math.BigDecimal;

public class Producto {
    private final Long idProducto;
    private final Categoria categoria;
    private final Laboratorio laboratorio;
    private final String codigoBarras;
    private final String nombre;
    private final String tipoProducto;
    private final BigDecimal precioUnitario;
    private final boolean activo;

    public Producto(Long idProducto, Categoria categoria, Laboratorio laboratorio, String codigoBarras,
                    String nombre, String tipoProducto, BigDecimal precioUnitario, boolean activo) {
        if (categoria == null || laboratorio == null) {
            throw new IllegalArgumentException("Todo producto requiere categoria y laboratorio (RN-01)");
        }
        if (codigoBarras == null || codigoBarras.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo de barras es obligatorio (HU-02)");
        }
        if (precioUnitario == null || precioUnitario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero (HU-02)");
        }
        this.idProducto = idProducto;
        this.categoria = categoria;
        this.laboratorio = laboratorio;
        this.codigoBarras = codigoBarras;
        this.nombre = nombre;
        this.tipoProducto = tipoProducto;
        this.precioUnitario = precioUnitario;
        this.activo = activo;
    }

    public Long getIdProducto() { return idProducto; }
    public Categoria getCategoria() { return categoria; }
    public Laboratorio getLaboratorio() { return laboratorio; }
    public String getCodigoBarras() { return codigoBarras; }
    public String getNombre() { return nombre; }
    public String getTipoProducto() { return tipoProducto; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public boolean isActivo() { return activo; }
}