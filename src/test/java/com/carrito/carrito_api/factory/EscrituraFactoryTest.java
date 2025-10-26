package com.carrito.carrito_api.factory;

import org.junit.Test;
import static org.junit.Assert.*;
import com.carrito.carrito_api.factory.EscrituraPermiso;
import com.carrito.carrito_api.factory.Permiso;

public class EscrituraFactoryTest {

    @Test
    public void testCrearPermiso() {
        EscrituraFactory factory = new EscrituraFactory();
        Permiso permiso = factory.crearPermiso();

        assertNotNull("El permiso no debe ser nulo", permiso);
        assertTrue("El permiso debe ser una instancia de EscrituraPermiso", permiso instanceof EscrituraPermiso);
    }
}
