package com.uisrael.TareaSemana1.presentacion.mapeadores;

import java.time.LocalDateTime;
import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Farmacia;
import com.uisrael.TareaSemana1.dominio.entidades.Rol;
import com.uisrael.TareaSemana1.dominio.entidades.Usuario;
import com.uisrael.TareaSemana1.presentacion.dto.UsuarioRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.UsuarioResponseDTO;

@Mapper(componentModel = "spring", uses = {IRolDtoMapper.class, IFarmaciaDtoMapper.class})
public interface IUsuarioDtoMapper {
    default Usuario toDomain(UsuarioRequestDTO dto) {
        if (dto == null) return null;
        Rol rol = new Rol(dto.getIdRol(), "ROL_REF", "Referencia");
        Farmacia farmacia = dto.getIdFarmacia() != null
                ? new Farmacia(dto.getIdFarmacia(), "FARM_REF", "ZONA", "DIR", "000", true)
                : null;
        return new Usuario(null, rol, farmacia, dto.getNombreCompleto(),
                dto.getCorreo(), dto.getPasswordHash(), true, LocalDateTime.now());
    }

    UsuarioResponseDTO toResponseDto(Usuario usuario);
}