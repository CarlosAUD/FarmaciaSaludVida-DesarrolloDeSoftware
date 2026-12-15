package com.uisrael.TareaSemana1.infraestructura.persistencia.jpa;

import java.io.Serializable;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "clientes")
public class ClienteJpa implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Long idCliente;

    @Column(nullable = false, unique = true, length = 13)
    private String identificacion;

    @Column(name = "nombre_razon", nullable = false, length = 120)
    private String nombreRazon;

    @Column(name = "tipo_cliente", nullable = false, length = 20)
    private String tipoCliente;

    @Column(name = "segmento_compra", nullable = false, length = 20)
    private String segmentoCompra = "REGULAR";

    @Column(nullable = false, length = 20)
    private String telefono;

    @Column(length = 100)
    private String correo;

    @Column(nullable = false)
    private String direccion;

    @Column(name = "zona_geografica", nullable = false, length = 80)
    private String zonaGeografica;
}