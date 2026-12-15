package com.uisrael.TareaSemana1.presentacion.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductoRequestDTO {
    @NotNull
    private Long idCategoria;

    @NotNull
    private Long idLaboratorio;

    @NotBlank
    private String codigoBarras;

    @NotBlank
    private String nombre;

    @NotBlank
    private String tipoProducto;

    @NotNull
    private BigDecimal precioUnitario;
}