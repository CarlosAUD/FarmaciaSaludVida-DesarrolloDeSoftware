package com.uisrael.TareaSemana1.aplicacion.casosuso.entrada;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Cliente;

public interface IClienteUseCase {
    Cliente crear(Cliente cliente);
    Optional<Cliente> buscarPorId(Long idCliente);
    Optional<Cliente> buscarPorIdentificacion(String identificacion);
    List<Cliente> listarTodos();
    void eliminar(Long idCliente);
}