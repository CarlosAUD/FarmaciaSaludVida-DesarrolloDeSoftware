package com.uisrael.TareaSemana1.presentacion.dto;

import lombok.Data;

@Data
public class LaboratorioResponseDTO {
    private Long idLaboratorio;
    private String razonSocial;
    private String ruc;
    private String telefono;
    private String correoContacto;
}