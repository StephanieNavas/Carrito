package com.carrito.carrito_api.factory;

import org.junit.Test;
import static org.junit.Assert.*;

public class EscrituraPermisoTest {

    @Test
    public void testDescripcion() {
        EscrituraPermiso permiso = new EscrituraPermiso();
        assertEquals("Permiso de solo escritura", permiso.getDescripcion());
    }

    @Test
    public void testPuedeLeer() {
        EscrituraPermiso permiso = new EscrituraPermiso();
        assertFalse(permiso.puedeLeer());
    }

    @Test
    public void testPuedeEscribir() {
        EscrituraPermiso permiso = new EscrituraPermiso();
        assertTrue(permiso.puedeEscribir());
    }
}
