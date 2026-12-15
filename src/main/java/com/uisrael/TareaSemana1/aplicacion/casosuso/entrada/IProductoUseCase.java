package com.uisrael.TareaSemana1.aplicacion.casosuso.entrada;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Producto;

public interface IProductoUseCase {
    Producto crear(Producto producto);
    Optional<Producto> buscarPorId(Long idProducto);
    Optional<Producto> buscarPorCodigoBarras(String codigoBarras);
    List<Producto> listarTodos();
    void eliminar(Long idProducto);
}