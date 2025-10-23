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
@Table(name = "inventario")
public class Inventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInventario;

    @OneToOne
    @JoinColumn(name = "producto_id", referencedColumnName = "idProducto", nullable = false, unique = true)
    private Productos producto;

    @Column(nullable = false)
    private int cantidadDisponibleInventario;

    @Column(nullable = false)
    private int stockMinimoInventario;
}
