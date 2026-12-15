package com.uisrael.TareaSemana1.presentacion.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana1.dominio.entidades.Categoria;
import com.uisrael.TareaSemana1.dominio.entidades.Laboratorio;
import com.uisrael.TareaSemana1.dominio.entidades.Producto;
import com.uisrael.TareaSemana1.presentacion.dto.ProductoRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.ProductoResponseDTO;

@Mapper(componentModel = "spring", uses = {ICategoriaDtoMapper.class, ILaboratorioDtoMapper.class})
public interface IProductoDtoMapper {
    default Producto toDomain(ProductoRequestDTO dto) {
        if (dto == null) return null;
        Categoria categoria = new Categoria(dto.getIdCategoria(), "CAT_REF", false);
        Laboratorio laboratorio = new Laboratorio(dto.getIdLaboratorio(), "LAB_REF", "0000000000001", null, null);
        return new Producto(null, categoria, laboratorio, dto.getCodigoBarras(),
                dto.getNombre(), dto.getTipoProducto(), dto.getPrecioUnitario(), true);
    }

    ProductoResponseDTO toResponseDto(Producto producto);
}