package com.uisrael.TareaSemana1.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FarmaciaRequestDTO {
    @NotBlank
    private String nombre;

    @NotBlank
    private String zonaGeografica;

    @NotBlank
    private String direccion;

    @NotBlank
    private String telefono;

    private boolean activa = true;
}