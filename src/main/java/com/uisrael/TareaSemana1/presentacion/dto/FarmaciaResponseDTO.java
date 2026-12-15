package com.uisrael.TareaSemana1.presentacion.dto;

import lombok.Data;

@Data
public class FarmaciaResponseDTO {
    private Long idFarmacia;
    private String nombre;
    private String zonaGeografica;
    private String direccion;
    private String telefono;
    private boolean activa;
}