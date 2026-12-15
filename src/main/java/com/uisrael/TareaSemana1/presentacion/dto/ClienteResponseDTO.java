package com.uisrael.TareaSemana1.presentacion.dto;

import lombok.Data;

@Data
public class ClienteResponseDTO {
    private Long idCliente;
    private String identificacion;
    private String nombreRazon;
    private String tipoCliente;
    private String segmentoCompra;
    private String telefono;
    private String correo;
    private String direccion;
    private String zonaGeografica;
}