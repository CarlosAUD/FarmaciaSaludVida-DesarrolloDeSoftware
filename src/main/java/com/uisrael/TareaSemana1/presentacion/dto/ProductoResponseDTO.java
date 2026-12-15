package com.uisrael.TareaSemana1.presentacion.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class ProductoResponseDTO {
    private Long idProducto;
    private CategoriaResponseDTO categoria;
    private LaboratorioResponseDTO laboratorio;
    private String codigoBarras;
    private String nombre;
    private String tipoProducto;
    private BigDecimal precioUnitario;
    private boolean activo;
}