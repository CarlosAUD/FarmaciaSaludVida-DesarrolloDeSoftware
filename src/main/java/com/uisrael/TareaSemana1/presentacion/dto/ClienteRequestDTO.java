package com.uisrael.TareaSemana1.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClienteRequestDTO {
    @NotBlank
    private String identificacion;

    @NotBlank
    private String nombreRazon;

    @NotBlank
    private String tipoCliente;

    private String segmentoCompra = "REGULAR";

    @NotBlank
    private String telefono;

    private String correo;

    @NotBlank
    private String direccion;

    @NotBlank
    private String zonaGeografica;
}