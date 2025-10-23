/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmarTech.SmarTech.model;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author kevin
 */
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "comprobantes")
public class Comprobantes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idComprobantes;

    @OneToOne
    @JoinColumn(name = "pedido_id", referencedColumnName = "idPedido", nullable = false, unique = true)
    private Pedido pedido;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoComprobante tipo;

    @Column(length = 20, nullable = false)
    private String numeroSerie;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date fechaEmision;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal montoGravado;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal montoIGV;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal montoTotal;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoComprobante estado;

    @Column(length = 100)
    private String hashCpe;

    @Lob
    private String pdfCpe;

    @PrePersist
    protected void onCreate() {
        this.fechaEmision = new Date();
    }
}

