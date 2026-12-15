package com.uisrael.TareaSemana1.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Pedido;
import com.uisrael.TareaSemana1.dominio.repositorios.IPedidoRepositorio;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.PedidoJpa;
import com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores.IPedidoJpaMapper;
import com.uisrael.TareaSemana1.infraestructura.repositorios.IPedidoJpaRepositorio;

public class PedidoRepositorioImpl implements IPedidoRepositorio {
    private final IPedidoJpaRepositorio jpaRepository;
    private final IPedidoJpaMapper entityMapper;

    public PedidoRepositorioImpl(IPedidoJpaRepositorio jpaRepository, IPedidoJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        PedidoJpa entity = entityMapper.toEntity(pedido);
        PedidoJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public Optional<Pedido> buscarPorId(Long idPedido) {
        return jpaRepository.findById(idPedido).map(entityMapper::toDomain);
    }

    @Override
    public List<Pedido> listarPorEstado(String estado) {
        return jpaRepository.listarPorEstado(estado).stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public List<Pedido> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long idPedido) {
        jpaRepository.deleteById(idPedido);
    }
}