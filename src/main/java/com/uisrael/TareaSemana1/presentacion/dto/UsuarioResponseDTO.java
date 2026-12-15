package com.uisrael.TareaSemana1.presentacion.dto;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class UsuarioResponseDTO {
    private Long idUsuario;
    private RolResponseDTO rol;
    private FarmaciaResponseDTO farmacia;
    private String nombreCompleto;
    private String correo;
    private boolean estado;
    private LocalDateTime fechaCreacion;
}