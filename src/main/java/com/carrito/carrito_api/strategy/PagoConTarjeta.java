package com.carrito.carrito_api.strategy;

public class PagoConTarjeta implements MetodoPagoStrategy {
    @Override
    public String procesarPago(Double monto) {
        return "Pago con tarjeta procesado por monto: Q" + monto;
    }
}