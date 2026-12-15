package com.uisrael.TareaSemana1.aplicacion.casosuso.impl;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IClienteUseCase;
import com.uisrael.TareaSemana1.dominio.entidades.Cliente;
import com.uisrael.TareaSemana1.dominio.repositorios.IClienteRepositorio;

public class ClienteUseCaseImpl implements IClienteUseCase {
    private final IClienteRepositorio clienteRepo;

    public ClienteUseCaseImpl(IClienteRepositorio clienteRepo) {
        this.clienteRepo = clienteRepo;
    }

    @Override
    public Cliente crear(Cliente cliente) {
        return clienteRepo.guardar(cliente);
    }

    @Override
    public Optional<Cliente> buscarPorId(Long idCliente) {
        return clienteRepo.buscarPorId(idCliente);
    }

    @Override
    public Optional<Cliente> buscarPorIdentificacion(String identificacion) {
        return clienteRepo.buscarPorIdentificacion(identificacion);
    }

    @Override
    public List<Cliente> listarTodos() {
        return clienteRepo.listarTodos();
    }

    @Override
    public void eliminar(Long idCliente) {
        clienteRepo.eliminar(idCliente);
    }
}