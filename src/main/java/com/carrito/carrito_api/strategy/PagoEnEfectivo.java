package com.carrito.carrito_api.strategy;

public class PagoEnEfectivo implements MetodoPagoStrategy {
    @Override
    public String procesarPago(Double monto) {
        return "Pago en efectivo registrado por monto: Q" + monto;
    }
}
