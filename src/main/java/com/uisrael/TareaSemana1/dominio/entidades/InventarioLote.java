package com.uisrael.TareaSemana1.dominio.entidades;

import java.time.LocalDate;

public class InventarioLote {
    private final Long idLote;
    private final Farmacia farmacia;
    private final Producto producto;
    private final String numeroLote;
    private final LocalDate fechaVencimiento;
    private final int stockActual;
    private final int stockMinimo;

    public InventarioLote(Long idLote, Farmacia farmacia, Producto producto, String numeroLote,
                          LocalDate fechaVencimiento, int stockActual, int stockMinimo) {
        if (farmacia == null || producto == null) throw new IllegalArgumentException("El lote debe pertenecer a una farmacia y producto");
        if (fechaVencimiento == null) throw new IllegalArgumentException("La fecha de vencimiento es obligatoria");
        if (stockActual < 0) throw new IllegalArgumentException("El stock no puede ser negativo");
        this.idLote = idLote;
        this.farmacia = farmacia;
        this.producto = producto;
        this.numeroLote = numeroLote;
        this.fechaVencimiento = fechaVencimiento;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo > 0 ? stockMinimo : 10;
    }

    public Long getIdLote() { return idLote; }
    public Farmacia getFarmacia() { return farmacia; }
    public Producto getProducto() { return producto; }
    public String getNumeroLote() { return numeroLote; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public int getStockActual() { return stockActual; }
    public int getStockMinimo() { return stockMinimo; }
}