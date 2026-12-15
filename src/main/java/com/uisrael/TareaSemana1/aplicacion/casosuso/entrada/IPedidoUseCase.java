package com.uisrael.TareaSemana1.aplicacion.casosuso.entrada;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Pedido;

public interface IPedidoUseCase {
    Pedido registrarPedido(Pedido pedido);
    Optional<Pedido> buscarPorId(Long idPedido);
    List<Pedido> listarPorEstado(String estado);
    List<Pedido> listarTodos();
    void eliminar(Long idPedido);
}