package com.carrito.carrito_api.factory;

import org.junit.Test;
import static org.junit.Assert.*;

public class LecturaEscrituraFactoryTest {

    @Test
    public void testCrearPermisoDevuelveLecturaEscrituraPermiso() {
        LecturaEscrituraFactory factory = new LecturaEscrituraFactory();
        Permiso permiso = factory.crearPermiso();

        assertNotNull(permiso);
        assertTrue(permiso instanceof LecturaEscrituraPermiso);
    }
}
