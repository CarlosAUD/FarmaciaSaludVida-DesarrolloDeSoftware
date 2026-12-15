package com.uisrael.TareaSemana1.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RolRequestDTO {
    @NotBlank
    private String nombreRol;

    @NotBlank
    private String descripcion;
}