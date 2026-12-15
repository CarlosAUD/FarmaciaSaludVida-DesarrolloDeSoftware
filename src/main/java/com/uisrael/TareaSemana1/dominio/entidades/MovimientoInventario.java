package com.uisrael.TareaSemana1.dominio.entidades;

import java.time.LocalDateTime;

public class MovimientoInventario {
    private final Long idMovimiento;
    private final InventarioLote lote;
    private final Usuario usuario;
    private final String tipoMovimiento;
    private final int cantidad;
    private final LocalDateTime fechaMovimiento;
    private final String observacion;

    public MovimientoInventario(Long idMovimiento, InventarioLote lote, Usuario usuario, String tipoMovimiento,
                                int cantidad, LocalDateTime fechaMovimiento, String observacion) {
        if (lote == null || usuario == null) throw new IllegalArgumentException("El movimiento requiere lote y usuario responsable");
        this.idMovimiento = idMovimiento;
        this.lote = lote;
        this.usuario = usuario;
        this.tipoMovimiento = tipoMovimiento;
        this.cantidad = cantidad;
        this.fechaMovimiento = fechaMovimiento != null ? fechaMovimiento : LocalDateTime.now();
        this.observacion = observacion;
    }

    public Long getIdMovimiento() { return idMovimiento; }
    public InventarioLote getLote() { return lote; }
    public Usuario getUsuario() { return usuario; }
    public String getTipoMovimiento() { return tipoMovimiento; }
    public int getCantidad() { return cantidad; }
    public LocalDateTime getFechaMovimiento() { return fechaMovimiento; }
    public String getObservacion() { return observacion; }
}