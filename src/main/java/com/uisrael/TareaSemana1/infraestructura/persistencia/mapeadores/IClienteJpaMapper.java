package com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Cliente;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.ClienteJpa;

@Mapper(componentModel = "spring")
public interface IClienteJpaMapper {
    Cliente toDomain(ClienteJpa entity);
    ClienteJpa toEntity(Cliente cliente);
}