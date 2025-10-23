/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmarTech.SmarTech.model;

import jakarta.persistence.*;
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
@Table(name = "usuarios_internos")
public class UsuariosInternos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuarioInterno;

    @Column(length = 100, nullable = false)
    private String nombreCompletoUsuario;

    @Column(length = 50, nullable = false, unique = true)
    private String usuario;

    @Column(name = "contrasenaUsuario", nullable = false)
    private String contrasenaUsuario;

    @Column(length = 30, nullable = false)
    private String rolUsuario;
}
