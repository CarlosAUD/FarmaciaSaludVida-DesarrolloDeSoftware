package com.uisrael.TareaSemana1.dominio.entidades;

public class Farmacia {
    private final Long idFarmacia;
    private final String nombre;
    private final String zonaGeografica;
    private final String direccion;
    private final String telefono;
    private final boolean activa;

    public Farmacia(Long idFarmacia, String nombre, String zonaGeografica, String direccion, String telefono, boolean activa) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la farmacia es obligatorio");
        }
        this.idFarmacia = idFarmacia;
        this.nombre = nombre;
        this.zonaGeografica = zonaGeografica;
        this.direccion = direccion;
        this.telefono = telefono;
        this.activa = activa;
    }

    public Long getIdFarmacia() { return idFarmacia; }
    public String getNombre() { return nombre; }
    public String getZonaGeografica() { return zonaGeografica; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }
    public boolean isActiva() { return activa; }
}