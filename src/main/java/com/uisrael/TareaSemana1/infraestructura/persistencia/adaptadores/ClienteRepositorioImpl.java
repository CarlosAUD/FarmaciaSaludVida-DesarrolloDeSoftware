package com.uisrael.TareaSemana1.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Cliente;
import com.uisrael.TareaSemana1.dominio.repositorios.IClienteRepositorio;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.ClienteJpa;
import com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores.IClienteJpaMapper;
import com.uisrael.TareaSemana1.infraestructura.repositorios.IClienteJpaRepositorio;

public class ClienteRepositorioImpl implements IClienteRepositorio {
    private final IClienteJpaRepositorio jpaRepository;
    private final IClienteJpaMapper entityMapper;

    public ClienteRepositorioImpl(IClienteJpaRepositorio jpaRepository, IClienteJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        ClienteJpa entity = entityMapper.toEntity(cliente);
        ClienteJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public Optional<Cliente> buscarPorId(Long idCliente) {
        return jpaRepository.findById(idCliente).map(entityMapper::toDomain);
    }

    @Override
    public Optional<Cliente> buscarPorIdentificacion(String identificacion) {
        return jpaRepository.buscarPorIdentificacion(identificacion).map(entityMapper::toDomain);
    }

    @Override
    public List<Cliente> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long idCliente) {
        jpaRepository.deleteById(idCliente);
    }
}