package com.carrito.carrito_api.factory;

import org.junit.Test;
import static org.junit.Assert.*;

public class LecturaEscrituraPermisoTest {

    @Test
    public void testDescripcion() {
        LecturaEscrituraPermiso permiso = new LecturaEscrituraPermiso();
        assertEquals("Permiso de lectura y escritura", permiso.getDescripcion());
    }

    @Test
    public void testPuedeLeer() {
        LecturaEscrituraPermiso permiso = new LecturaEscrituraPermiso();
        assertTrue(permiso.puedeLeer());
    }

    @Test
    public void testPuedeEscribir() {
        LecturaEscrituraPermiso permiso = new LecturaEscrituraPermiso();
        assertTrue(permiso.puedeEscribir());
    }
}
