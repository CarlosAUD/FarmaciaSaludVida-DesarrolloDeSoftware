package com.uisrael.TareaSemana1.infraestructura.persistencia.jpa;

import java.io.Serializable;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "laboratorios")
public class LaboratorioJpa implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_laboratorio")
    private Long idLaboratorio;

    @Column(name = "razon_social", nullable = false, length = 120)
    private String razonSocial;

    @Column(nullable = false, unique = true, length = 13)
    private String ruc;

    @Column(length = 20)
    private String telefono;

    @Column(name = "correo_contacto", length = 100)
    private String correoContacto;
}