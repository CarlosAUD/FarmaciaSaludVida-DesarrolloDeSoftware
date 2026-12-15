package com.uisrael.TareaSemana1.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.*;
import com.uisrael.TareaSemana1.aplicacion.casosuso.impl.*;
import com.uisrael.TareaSemana1.dominio.repositorios.*;
import com.uisrael.TareaSemana1.infraestructura.persistencia.adaptadores.*;
import com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores.*;
import com.uisrael.TareaSemana1.infraestructura.repositorios.*;

@Configuration
public class BeanConfig {

    @Bean
    public IRolRepositorio rolRepositorio(IRolJpaRepositorio jpaRepository, IRolJpaMapper mapper) {
        return new RolRepositorioImpl(jpaRepository, mapper);
    }

    @Bean
    public IRolUseCase rolUseCase(IRolRepositorio repositorio) {
        return new RolUseCaseImpl(repositorio);
    }

    @Bean
    public IFarmaciaRepositorio farmaciaRepositorio(IFarmaciaJpaRepositorio jpaRepository, IFarmaciaJpaMapper mapper) {
        return new FarmaciaRepositorioImpl(jpaRepository, mapper);
    }

    @Bean
    public IFarmaciaUseCase farmaciaUseCase(IFarmaciaRepositorio repositorio) {
        return new FarmaciaUseCaseImpl(repositorio);
    }

    @Bean
    public IUsuarioRepositorio usuarioRepositorio(IUsuarioJpaRepositorio jpaRepository, IUsuarioJpaMapper mapper) {
        return new UsuarioRepositorioImpl(jpaRepository, mapper);
    }

    @Bean
    public IUsuarioUseCase usuarioUseCase(IUsuarioRepositorio repositorio) {
        return new UsuarioUseCaseImpl(repositorio);
    }

    @Bean
    public ICategoriaRepositorio categoriaRepositorio(ICategoriaJpaRepositorio jpaRepository, ICategoriaJpaMapper mapper) {
        return new CategoriaRepositorioImpl(jpaRepository, mapper);
    }

    @Bean
    public ICategoriaUseCase categoriaUseCase(ICategoriaRepositorio repositorio) {
        return new CategoriaUseCaseImpl(repositorio);
    }

    @Bean
    public ILaboratorioRepositorio laboratorioRepositorio(ILaboratorioJpaRepositorio jpaRepository, ILaboratorioJpaMapper mapper) {
        return new LaboratorioRepositorioImpl(jpaRepository, mapper);
    }

    @Bean
    public ILaboratorioUseCase laboratorioUseCase(ILaboratorioRepositorio repositorio) {
        return new LaboratorioUseCaseImpl(repositorio);
    }

    @Bean
    public IProductoRepositorio productoRepositorio(IProductoJpaRepositorio jpaRepository, IProductoJpaMapper mapper) {
        return new ProductoRepositorioImpl(jpaRepository, mapper);
    }

    @Bean
    public IProductoUseCase productoUseCase(IProductoRepositorio repositorio) {
        return new ProductoUseCaseImpl(repositorio);
    }

    @Bean
    public IInventarioLoteRepositorio inventarioLoteRepositorio(IInventarioLoteJpaRepositorio jpaRepository, IInventarioLoteJpaMapper mapper) {
        return new InventarioLoteRepositorioImpl(jpaRepository, mapper);
    }

    @Bean
    public IInventarioLoteUseCase inventarioLoteUseCase(IInventarioLoteRepositorio repositorio) {
        return new InventarioLoteUseCaseImpl(repositorio);
    }

    @Bean
    public IMovimientoInventarioRepositorio movimientoInventarioRepositorio(IMovimientoInventarioJpaRepositorio jpaRepository, IMovimientoInventarioJpaMapper mapper) {
        return new MovimientoInventarioRepositorioImpl(jpaRepository, mapper);
    }

    @Bean
    public IMovimientoInventarioUseCase movimientoInventarioUseCase(IMovimientoInventarioRepositorio repositorio) {
        return new MovimientoInventarioUseCaseImpl(repositorio);
    }

    @Bean
    public IClienteRepositorio clienteRepositorio(IClienteJpaRepositorio jpaRepository, IClienteJpaMapper mapper) {
        return new ClienteRepositorioImpl(jpaRepository, mapper);
    }

    @Bean
    public IClienteUseCase clienteUseCase(IClienteRepositorio repositorio) {
        return new ClienteUseCaseImpl(repositorio);
    }

    @Bean
    public IPedidoRepositorio pedidoRepositorio(IPedidoJpaRepositorio jpaRepository, IPedidoJpaMapper mapper) {
        return new PedidoRepositorioImpl(jpaRepository, mapper);
    }

    @Bean
    public IPedidoUseCase pedidoUseCase(IPedidoRepositorio pedidoRepo, IInventarioLoteRepositorio loteRepo) {
        return new PedidoUseCaseImpl(pedidoRepo, loteRepo);
    }
}