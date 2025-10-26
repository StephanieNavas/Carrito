package com.carrito.carrito_api.factory;

import org.junit.Test;
import static org.junit.Assert.*;

public class LecturaPermisoTest {

    @Test
    public void testDescripcion() {
        LecturaPermiso permiso = new LecturaPermiso();
        assertEquals("Permiso de solo lectura", permiso.getDescripcion());
    }

    @Test
    public void testPuedeLeer() {
        LecturaPermiso permiso = new LecturaPermiso();
        assertTrue(permiso.puedeLeer());
    }

    @Test
    public void testPuedeEscribir() {
        LecturaPermiso permiso = new LecturaPermiso();
        assertFalse(permiso.puedeEscribir());
    }
}
