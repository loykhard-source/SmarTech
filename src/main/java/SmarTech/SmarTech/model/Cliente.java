/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmarTech.SmarTech.model;

import jakarta.persistence.*;
import java.util.Date;
import lombok.*;
/**
 *
 * @author kevin
 */
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCliente;

    @Column(length = 100, nullable = false)
    private String nombreCliente;

    @Column(length = 100, nullable = false)
    private String apellidoCliente;

    @Column(length = 120, unique = true, nullable = false)
    private String correoCliente;

    @Column(length = 20)
    private String telefonoCliente;

    @Column(length = 255)
    private String direccionCliente;

    @Column(name = "contrasenaCliente", nullable = false)
    private String contrasenaCliente;

    private int esInvitado;

    private int actualizaContrasenaCliente;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date fechaRegistroCliente;
}
