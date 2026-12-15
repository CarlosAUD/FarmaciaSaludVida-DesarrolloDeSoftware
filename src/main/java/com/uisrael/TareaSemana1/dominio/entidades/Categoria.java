package com.uisrael.TareaSemana1.dominio.entidades;

public class Categoria {
    private final Long idCategoria;
    private final String nombre;
    private final boolean requiereReceta;

    public Categoria(Long idCategoria, String nombre, boolean requiereReceta) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la categoria es obligatorio");
        }
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.requiereReceta = requiereReceta;
    }

    public Long getIdCategoria() { return idCategoria; }
    public String getNombre() { return nombre; }
    public boolean isRequiereReceta() { return requiereReceta; }
}