package com.uisrael.TareaSemana1.dominio.entidades;

import java.math.BigDecimal;

public class DetallePedido {
    private final Long idDetalle;
    private final InventarioLote lote;
    private final int cantidad;
    private final BigDecimal precioUnitario;
    private final BigDecimal subtotal;

    public DetallePedido(Long idDetalle, InventarioLote lote, int cantidad, BigDecimal precioUnitario) {
        if (lote == null) throw new IllegalArgumentException("Cada detalle debe vincularse a un lote (RN-02)");
        if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        this.idDetalle = idDetalle;
        this.lote = lote;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }

    public Long getIdDetalle() { return idDetalle; }
    public InventarioLote getLote() { return lote; }
    public int getCantidad() { return cantidad; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public BigDecimal getSubtotal() { return subtotal; }
}