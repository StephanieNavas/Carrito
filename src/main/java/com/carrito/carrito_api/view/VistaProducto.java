package com.carrito.carrito_api.view;

import lombok.Data;

@Data
public class VistaProducto {
    private String nombre;
    private String descripcion;
    private Double precio;

    public VistaProducto(String nombre, String descripcion, Double precio) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }
}