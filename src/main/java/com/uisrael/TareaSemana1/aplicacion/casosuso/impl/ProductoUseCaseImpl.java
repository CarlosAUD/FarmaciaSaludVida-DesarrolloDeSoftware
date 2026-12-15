package com.uisrael.TareaSemana1.aplicacion.casosuso.impl;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IProductoUseCase;
import com.uisrael.TareaSemana1.dominio.entidades.Producto;
import com.uisrael.TareaSemana1.dominio.repositorios.IProductoRepositorio;

public class ProductoUseCaseImpl implements IProductoUseCase {
    private final IProductoRepositorio productoRepo;

    public ProductoUseCaseImpl(IProductoRepositorio productoRepo) {
        this.productoRepo = productoRepo;
    }

    @Override
    public Producto crear(Producto producto) {
        return productoRepo.guardar(producto);
    }

    @Override
    public Optional<Producto> buscarPorId(Long idProducto) {
        return productoRepo.buscarPorId(idProducto);
    }

    @Override
    public Optional<Producto> buscarPorCodigoBarras(String codigoBarras) {
        return productoRepo.buscarPorCodigoBarras(codigoBarras);
    }

    @Override
    public List<Producto> listarTodos() {
        return productoRepo.listarTodos();
    }

    @Override
    public void eliminar(Long idProducto) {
        productoRepo.eliminar(idProducto);
    }
}