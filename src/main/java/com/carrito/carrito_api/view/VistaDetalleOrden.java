package com.carrito.carrito_api.view;

import lombok.Data;

@Data
public class VistaDetalleOrden {
    private String nombreProducto;
    private Integer cantidad;
    private Double precioUnitario;
    private Double subtotal;

    public VistaDetalleOrden(String nombreProducto, Integer cantidad, Double precioUnitario, Double subtotal){
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }
}
