package com.uisrael.TareaSemana1.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "pedidos")
public class PedidoJpa implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private Long idPedido;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_cliente", nullable = false)
    private ClienteJpa cliente;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_farmacia_origen", nullable = false)
    private FarmaciaJpa farmaciaOrigen;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_usuario_vende", nullable = false)
    private UsuarioJpa usuarioVende;

    @Column(name = "canal_venta", nullable = false, length = 20)
    private String canalVenta;

    @Column(name = "estado_pedido", nullable = false, length = 25)
    private String estadoPedido = "CREADO";

    @Column(name = "fecha_pedido", nullable = false)
    private LocalDateTime fechaPedido;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<DetallePedidoJpa> detalles = new ArrayList<>();
}