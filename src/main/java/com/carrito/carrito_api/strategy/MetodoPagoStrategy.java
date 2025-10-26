package com.carrito.carrito_api.strategy;

public interface MetodoPagoStrategy {
    String procesarPago(Double monto);
}