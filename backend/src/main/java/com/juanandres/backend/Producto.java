package com.juanandres.backend;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// Cada objeto Producto es una fila de la tabla "producto"
@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    private int stock;

    protected Producto() {}

    public Producto(String nombre, int stock) {
        this.nombre = nombre;
        this.stock = stock;
    }

    public Integer getId() { return id; }

    public String getNombre() { return nombre; }

    public int getStock() { return stock; }
}
