package com.bas_haz.spring.app.entities;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="producto")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;//private es para el alcance de los datos
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "Precio")
    private BigDecimal precio;
    @Column(name = "stock")
    private Integer stock;

}
