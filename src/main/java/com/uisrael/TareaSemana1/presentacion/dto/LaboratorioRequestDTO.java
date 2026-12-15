package com.uisrael.TareaSemana1.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LaboratorioRequestDTO {
    @NotBlank
    private String razonSocial;

    @NotBlank
    private String ruc;

    private String telefono;
    private String correoContacto;
}