package com.uisrael.TareaSemana1.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoriaRequestDTO {
    @NotBlank
    private String nombre;

    private boolean requiereReceta;
}