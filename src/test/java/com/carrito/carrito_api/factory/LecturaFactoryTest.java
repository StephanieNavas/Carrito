package com.carrito.carrito_api.factory;

import com.carrito.carrito_api.factory.LecturaPermiso;
import com.carrito.carrito_api.factory.Permiso;
import org.junit.Test;

import static org.junit.Assert.*;

public class LecturaFactoryTest {

    @Test
    public void testCrearPermisoDevuelveLecturaPermiso() {
        LecturaFactory factory = new LecturaFactory();
        Permiso permiso = factory.crearPermiso();

        assertNotNull(permiso);
        assertTrue(permiso instanceof LecturaPermiso);
    }
}
