package com.carrito.carrito_api.view;

import org.junit.Test;

import java.time.LocalDateTime;

import static org.junit.Assert.*;

public class VistaOrdenTest {

    @Test
    public void testConstructorYGetters() {
        LocalDateTime fecha = LocalDateTime.of(2025, 10, 23, 19, 30);
        VistaOrden orden = new VistaOrden(1L, "Marisol", fecha, 250.0);

        assertEquals(Long.valueOf(1), orden.getIdOrden());
        assertEquals("Marisol", orden.getNombreUsuario());
        assertEquals(fecha, orden.getFecha());
        assertEquals(Double.valueOf(250.0), orden.getTotal());
    }

    @Test
    public void testSetters() {
        VistaOrden orden = new VistaOrden(1L, "Marisol", LocalDateTime.now(), 250.0);

        orden.setIdOrden(2L);
        orden.setNombreUsuario("Carlos");
        LocalDateTime nuevaFecha = LocalDateTime.of(2025, 11, 1, 10, 0);
        orden.setFecha(nuevaFecha);
        orden.setTotal(300.0);

        assertEquals(Long.valueOf(2), orden.getIdOrden());
        assertEquals("Carlos", orden.getNombreUsuario());
        assertEquals(nuevaFecha, orden.getFecha());
        assertEquals(Double.valueOf(300.0), orden.getTotal());
    }

    @Test
    public void testEqualsAndHashCode() {
        LocalDateTime fecha = LocalDateTime.of(2025, 10, 23, 19, 30);
        VistaOrden o1 = new VistaOrden(1L, "Marisol", fecha, 250.0);
        VistaOrden o2 = new VistaOrden(1L, "Marisol", fecha, 250.0);

        assertTrue(o1.equals(o2));
        assertEquals(o1.hashCode(), o2.hashCode());
    }

    @Test
    public void testToString() {
        LocalDateTime fecha = LocalDateTime.of(2025, 10, 23, 19, 30);
        VistaOrden orden = new VistaOrden(1L, "Marisol", fecha, 250.0);
        String texto = orden.toString();

        assertTrue(texto.contains("Marisol"));
        assertTrue(texto.contains("250.0"));
        assertTrue(texto.contains("2025"));
    }
}
