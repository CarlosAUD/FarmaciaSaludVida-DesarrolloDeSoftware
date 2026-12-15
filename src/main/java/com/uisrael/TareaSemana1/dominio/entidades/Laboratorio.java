package com.uisrael.TareaSemana1.dominio.entidades;

public class Laboratorio {
    private final Long idLaboratorio;
    private final String razonSocial;
    private final String ruc;
    private final String telefono;
    private final String correoContacto;

    public Laboratorio(Long idLaboratorio, String razonSocial, String ruc, String telefono, String correoContacto) {
        if (razonSocial == null || razonSocial.trim().isEmpty()) throw new IllegalArgumentException("La razon social es obligatoria");
        if (ruc == null || ruc.trim().isEmpty()) throw new IllegalArgumentException("El RUC del laboratorio es obligatorio");
        this.idLaboratorio = idLaboratorio;
        this.razonSocial = razonSocial;
        this.ruc = ruc;
        this.telefono = telefono;
        this.correoContacto = correoContacto;
    }

    public Long getIdLaboratorio() { return idLaboratorio; }
    public String getRazonSocial() { return razonSocial; }
    public String getRuc() { return ruc; }
    public String getTelefono() { return telefono; }
    public String getCorreoContacto() { return correoContacto; }
}