package com.carrito.carrito_api.strategy;

public class ProcesadorPago {
    private MetodoPagoStrategy estrategia;

    public void setEstrategia(MetodoPagoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public String ejecutarPago(Double monto) {
        return estrategia.procesarPago(monto);
    }
}
