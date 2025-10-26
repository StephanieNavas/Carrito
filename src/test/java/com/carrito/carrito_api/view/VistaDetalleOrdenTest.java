package com.carrito.carrito_api.view;

import org.junit.Test;
import static org.junit.Assert.*;

public class VistaDetalleOrdenTest {

    @Test
    public void testConstructorYGetters() {
        VistaDetalleOrden vista = new VistaDetalleOrden("Mouse", 2, 50.0, 100.0);

        assertEquals("Mouse", vista.getNombreProducto());
        assertEquals(Integer.valueOf(2), vista.getCantidad());
        assertEquals(Double.valueOf(50.0), vista.getPrecioUnitario());
        assertEquals(Double.valueOf(100.0), vista.getSubtotal());
    }

    @Test
    public void testSetters() {
        VistaDetalleOrden vista = new VistaDetalleOrden("Mouse", 2, 50.0, 100.0);

        vista.setNombreProducto("Teclado");
        vista.setCantidad(3);
        vista.setPrecioUnitario(75.0);
        vista.setSubtotal(225.0);

        assertEquals("Teclado", vista.getNombreProducto());
        assertEquals(Integer.valueOf(3), vista.getCantidad());
        assertEquals(Double.valueOf(75.0), vista.getPrecioUnitario());
        assertEquals(Double.valueOf(225.0), vista.getSubtotal());
    }

    @Test
    public void testEqualsAndHashCode() {
        VistaDetalleOrden vista1 = new VistaDetalleOrden("Mouse", 2, 50.0, 100.0);
        VistaDetalleOrden vista2 = new VistaDetalleOrden("Mouse", 2, 50.0, 100.0);

        assertTrue(vista1.equals(vista2));
        assertEquals(vista1.hashCode(), vista2.hashCode());
    }

    @Test
    public void testToString() {
        VistaDetalleOrden vista = new VistaDetalleOrden("Mouse", 2, 50.0, 100.0);
        String texto = vista.toString();

        assertTrue(texto.contains("Mouse"));
        assertTrue(texto.contains("2"));
        assertTrue(texto.contains("50.0"));
        assertTrue(texto.contains("100.0"));
    }
}
