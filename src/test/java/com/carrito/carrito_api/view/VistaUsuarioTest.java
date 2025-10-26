package com.carrito.carrito_api.view;

import org.junit.Test;
import static org.junit.Assert.*;

public class VistaUsuarioTest {

    @Test
    public void testConstructorYGetters() {
        VistaUsuario usuario = new VistaUsuario(1L, "Marisol", "ADMIN");

        assertEquals(Long.valueOf(1), usuario.getId());
        assertEquals("Marisol", usuario.getNombre());
        assertEquals("ADMIN", usuario.getRol());
    }

    @Test
    public void testSetters() {
        VistaUsuario usuario = new VistaUsuario(1L, "Marisol", "ADMIN");

        usuario.setId(2L);
        usuario.setNombre("Carlos");
        usuario.setRol("CLIENTE");

        assertEquals(Long.valueOf(2), usuario.getId());
        assertEquals("Carlos", usuario.getNombre());
        assertEquals("CLIENTE", usuario.getRol());
    }

    @Test
    public void testEqualsAndHashCode() {
        VistaUsuario u1 = new VistaUsuario(1L, "Marisol", "ADMIN");
        VistaUsuario u2 = new VistaUsuario(1L, "Marisol", "ADMIN");

        assertTrue(u1.equals(u2));
        assertEquals(u1.hashCode(), u2.hashCode());
    }

    @Test
    public void testToString() {
        VistaUsuario usuario = new VistaUsuario(1L, "Marisol", "ADMIN");
        String texto = usuario.toString();

        assertTrue(texto.contains("Marisol"));
        assertTrue(texto.contains("ADMIN"));
        assertTrue(texto.contains("1"));
    }
}
