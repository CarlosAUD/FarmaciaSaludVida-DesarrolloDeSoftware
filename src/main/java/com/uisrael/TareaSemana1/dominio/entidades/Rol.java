package com.uisrael.TareaSemana1.dominio.entidades;

public class Rol {
    private final Long idRol;
    private final String nombreRol;
    private final String descripcion;

    public Rol(Long idRol, String nombreRol, String descripcion) {
        if (nombreRol == null || nombreRol.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del rol es obligatorio");
        }
        this.idRol = idRol;
        this.nombreRol = nombreRol;
        this.descripcion = descripcion;
    }

    public Long getIdRol() { return idRol; }
    public String getNombreRol() { return nombreRol; }
    public String getDescripcion() { return descripcion; }
}