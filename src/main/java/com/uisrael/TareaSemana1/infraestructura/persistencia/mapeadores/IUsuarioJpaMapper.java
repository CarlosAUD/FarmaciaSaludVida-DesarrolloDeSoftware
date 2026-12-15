package com.uisrael.TareaSemana1.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Usuario;
import com.uisrael.TareaSemana1.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring", uses = {IRolJpaMapper.class, IFarmaciaJpaMapper.class})
public interface IUsuarioJpaMapper {
    Usuario toDomain(UsuarioJpa entity);
    UsuarioJpa toEntity(Usuario usuario);
}