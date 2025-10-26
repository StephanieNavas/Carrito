package com.carrito.carrito_api.strategy;

import org.junit.Test;
import static org.junit.Assert.*;

public class PagoConTransferenciaTest {

    @Test
    public void testProcesarPago() {
        MetodoPagoStrategy estrategia = new PagoConTransferencia();
        Double monto = 300.0;

        String resultado = estrategia.procesarPago(monto);

        assertEquals("Pago con transferencia confirmado por monto: Q300.0", resultado);
    }
}
