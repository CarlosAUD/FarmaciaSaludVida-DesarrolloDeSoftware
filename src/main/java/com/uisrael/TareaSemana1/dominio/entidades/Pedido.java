package com.uisrael.TareaSemana1.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Pedido {
    private final Long idPedido;
    private final Cliente cliente;
    private final Farmacia farmaciaOrigen;
    private final Usuario usuarioVende;
    private final String canalVenta;
    private final String estadoPedido;
    private final LocalDateTime fechaPedido;
    private final BigDecimal total;
    private final List<DetallePedido> detalles;

    public Pedido(Long idPedido, Cliente cliente, Farmacia farmaciaOrigen, Usuario usuarioVende,
                  String canalVenta, String estadoPedido, LocalDateTime fechaPedido,
                  BigDecimal total, List<DetallePedido> detalles) {
        if (cliente == null || farmaciaOrigen == null || usuarioVende == null) {
            throw new IllegalArgumentException("El pedido requiere cliente, farmacia de origen y vendedor");
        }
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.farmaciaOrigen = farmaciaOrigen;
        this.usuarioVende = usuarioVende;
        this.canalVenta = canalVenta;
        this.estadoPedido = (estadoPedido == null || estadoPedido.isBlank()) ? "CREADO" : estadoPedido;
        this.fechaPedido = fechaPedido != null ? fechaPedido : LocalDateTime.now();
        this.total = total;
        this.detalles = detalles;
    }

    public Long getIdPedido() { return idPedido; }
    public Cliente getCliente() { return cliente; }
    public Farmacia getFarmaciaOrigen() { return farmaciaOrigen; }
    public Usuario getUsuarioVende() { return usuarioVende; }
    public String getCanalVenta() { return canalVenta; }
    public String getEstadoPedido() { return estadoPedido; }
    public LocalDateTime getFechaPedido() { return fechaPedido; }
    public BigDecimal getTotal() { return total; }
    public List<DetallePedido> getDetalles() { return detalles; }
}