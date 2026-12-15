package com.uisrael.TareaSemana1.aplicacion.casosuso.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IPedidoUseCase;
import com.uisrael.TareaSemana1.dominio.entidades.DetallePedido;
import com.uisrael.TareaSemana1.dominio.entidades.InventarioLote;
import com.uisrael.TareaSemana1.dominio.entidades.Pedido;
import com.uisrael.TareaSemana1.dominio.repositorios.IInventarioLoteRepositorio;
import com.uisrael.TareaSemana1.dominio.repositorios.IPedidoRepositorio;

public class PedidoUseCaseImpl implements IPedidoUseCase {
    private final IPedidoRepositorio pedidoRepo;
    private final IInventarioLoteRepositorio loteRepo;

    public PedidoUseCaseImpl(IPedidoRepositorio pedidoRepo, IInventarioLoteRepositorio loteRepo) {
        this.pedidoRepo = pedidoRepo;
        this.loteRepo = loteRepo;
    }

    @Override
    public Pedido registrarPedido(Pedido pedido) {
        if (pedido.getDetalles() == null || pedido.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("El pedido debe contener al menos un detalle");
        }

        BigDecimal totalCalculado = BigDecimal.ZERO;
        List<DetallePedido> detallesValidados = new ArrayList<>();

        for (DetallePedido det : pedido.getDetalles()) {
            InventarioLote loteReal = loteRepo.buscarPorId(det.getLote().getIdLote())
                    .orElseThrow(() -> new IllegalArgumentException("Lote no encontrado: ID " + det.getLote().getIdLote()));

            if (!loteReal.getFechaVencimiento().isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Producto caducado en lote " + loteReal.getNumeroLote() + " (RN-02)");
            }

            if (loteReal.getStockActual() < det.getCantidad()) {
                throw new IllegalArgumentException("Stock insuficiente en lote " + loteReal.getNumeroLote()
                        + ". Disponible: " + loteReal.getStockActual());
            }

            InventarioLote loteActualizado = new InventarioLote(
                    loteReal.getIdLote(),
                    loteReal.getFarmacia(),
                    loteReal.getProducto(),
                    loteReal.getNumeroLote(),
                    loteReal.getFechaVencimiento(),
                    loteReal.getStockActual() - det.getCantidad(),
                    loteReal.getStockMinimo()
            );
            loteRepo.guardar(loteActualizado);

            DetallePedido detValidado = new DetallePedido(
                    det.getIdDetalle(),
                    loteActualizado,
                    det.getCantidad(),
                    det.getPrecioUnitario()
            );
            detallesValidados.add(detValidado);
            totalCalculado = totalCalculado.add(detValidado.getSubtotal());
        }

        Pedido pedidoFinal = new Pedido(
                pedido.getIdPedido(),
                pedido.getCliente(),
                pedido.getFarmaciaOrigen(),
                pedido.getUsuarioVende(),
                pedido.getCanalVenta(),
                pedido.getEstadoPedido(),
                pedido.getFechaPedido(),
                totalCalculado,
                detallesValidados
        );

        return pedidoRepo.guardar(pedidoFinal);
    }

    @Override
    public Optional<Pedido> buscarPorId(Long idPedido) {
        return pedidoRepo.buscarPorId(idPedido);
    }

    @Override
    public List<Pedido> listarPorEstado(String estado) {
        return pedidoRepo.listarPorEstado(estado);
    }

    @Override
    public List<Pedido> listarTodos() {
        return pedidoRepo.listarTodos();
    }

    @Override
    public void eliminar(Long idPedido) {
        pedidoRepo.eliminar(idPedido);
    }
}