package com.uisrael.TareaSemana1.dominio.entidades;

import java.time.LocalDateTime;

public class Usuario {
    private final Long idUsuario;
    private final Rol rol;
    private final Farmacia farmacia;
    private final String nombreCompleto;
    private final String correo;
    private final String passwordHash;
    private final boolean estado;
    private final LocalDateTime fechaCreacion;

    public Usuario(Long idUsuario, Rol rol, Farmacia farmacia, String nombreCompleto, String correo,
                   String passwordHash, boolean estado, LocalDateTime fechaCreacion) {
        if (rol == null) throw new IllegalArgumentException("El usuario debe tener un rol asignado");
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) throw new IllegalArgumentException("El nombre es obligatorio");
        if (correo == null || correo.trim().isEmpty()) throw new IllegalArgumentException("El correo es obligatorio");
        this.idUsuario = idUsuario;
        this.rol = rol;
        this.farmacia = farmacia;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.passwordHash = passwordHash;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion != null ? fechaCreacion : LocalDateTime.now();
    }

    public Long getIdUsuario() { return idUsuario; }
    public Rol getRol() { return rol; }
    public Farmacia getFarmacia() { return farmacia; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getCorreo() { return correo; }
    public String getPasswordHash() { return passwordHash; }
    public boolean isEstado() { return estado; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
}