package com.bas_haz.spring.app.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "categoria")
public class Categoria {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY )
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre")
    private String nombre;
    
}
