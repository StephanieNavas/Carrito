package com.carrito.carrito_api.strategy;

import org.junit.Test;
import static org.junit.Assert.*;

public class PagoConTarjetaTest {

    @Test
    public void testProcesarPago() {
        MetodoPagoStrategy estrategia = new PagoConTarjeta();
        Double monto = 150.0;

        String resultado = estrategia.procesarPago(monto);

        assertEquals("Pago con tarjeta procesado por monto: Q150.0", resultado);
    }
}
