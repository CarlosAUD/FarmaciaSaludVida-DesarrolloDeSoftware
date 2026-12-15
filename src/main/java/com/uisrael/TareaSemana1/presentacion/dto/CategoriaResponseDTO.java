package com.uisrael.TareaSemana1.presentacion.dto;

import lombok.Data;

@Data
public class CategoriaResponseDTO {
    private Long idCategoria;
    private String nombre;
    private boolean requiereReceta;
}