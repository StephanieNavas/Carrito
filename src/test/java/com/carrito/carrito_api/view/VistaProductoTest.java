package com.carrito.carrito_api.view;

import org.junit.Test;
import static org.junit.Assert.*;

public class VistaProductoTest {

    @Test
    public void testConstructorYGetters() {
        VistaProducto producto = new VistaProducto("Mouse", "Mouse inalámbrico", 99.99);

        assertEquals("Mouse", producto.getNombre());
        assertEquals("Mouse inalámbrico", producto.getDescripcion());
        assertEquals(Double.valueOf(99.99), producto.getPrecio());
    }

    @Test
    public void testSetters() {
        VistaProducto producto = new VistaProducto("Mouse", "Mouse inalámbrico", 99.99);

        producto.setNombre("Teclado");
        producto.setDescripcion("Teclado mecánico");
        producto.setPrecio(150.0);

        assertEquals("Teclado", producto.getNombre());
        assertEquals("Teclado mecánico", producto.getDescripcion());
        assertEquals(Double.valueOf(150.0), producto.getPrecio());
    }

    @Test
    public void testEqualsAndHashCode() {
        VistaProducto p1 = new VistaProducto("Mouse", "Mouse inalámbrico", 99.99);
        VistaProducto p2 = new VistaProducto("Mouse", "Mouse inalámbrico", 99.99);

        assertTrue(p1.equals(p2));
        assertEquals(p1.hashCode(), p2.hashCode());
    }

    @Test
    public void testToString() {
        VistaProducto producto = new VistaProducto("Mouse", "Mouse inalámbrico", 99.99);
        String texto = producto.toString();

        assertTrue(texto.contains("Mouse"));
        assertTrue(texto.contains("inalámbrico"));
        assertTrue(texto.contains("99.99"));
    }
}
