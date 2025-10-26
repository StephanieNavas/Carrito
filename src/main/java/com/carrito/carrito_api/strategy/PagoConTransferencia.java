package com.carrito.carrito_api.strategy;

public class PagoConTransferencia implements MetodoPagoStrategy {
    @Override
    public String procesarPago(Double monto) {
        return "Pago con transferencia confirmado por monto: Q" + monto;
    }
}
