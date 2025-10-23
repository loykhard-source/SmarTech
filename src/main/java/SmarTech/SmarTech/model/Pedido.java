/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmarTech.SmarTech.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import lombok.*;

/**
 *
 * @author kevin
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPedido;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "empleado_id", nullable = false)
    private UsuariosInternos empleado;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaPedido;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEntregaReal;

    @Enumerated(EnumType.STRING)
    private EstadoPedido estado;

    @Enumerated(EnumType.STRING)
    private ModalidadEntrega modalidadEntrega;

    @Column(length = 200)
    private String direccionEntrega;

    @Column(precision = 10, scale = 2)
    private BigDecimal subtotal;

    @Column(precision = 10, scale = 2)
    private BigDecimal descuentoTotal;

    @Column(precision = 10, scale = 2)
    private BigDecimal igvTotal;

    @Column(precision = 10, scale = 2)
    private BigDecimal total;

    @Column(length = 255)
    private String observaciones;
}
