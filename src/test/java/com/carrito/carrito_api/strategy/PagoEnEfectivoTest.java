package com.carrito.carrito_api.strategy;

import org.junit.Test;
import static org.junit.Assert.*;

public class PagoEnEfectivoTest {

    @Test
    public void testProcesarPago() {
        MetodoPagoStrategy estrategia = new PagoEnEfectivo();
        Double monto = 250.0;

        String resultado = estrategia.procesarPago(monto);

        assertEquals("Pago en efectivo registrado por monto: Q250.0", resultado);
    }
}
