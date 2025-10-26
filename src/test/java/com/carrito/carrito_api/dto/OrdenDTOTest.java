package com.carrito.carrito_api.dto;

import org.junit.Test;

import java.math.BigDecimal;

import static org.junit.Assert.*;

public class OrdenDTOTest {

    @Test
    public void testConstructorYGetters() {
        OrdenDTO dto = new OrdenDTO("ORD-001", 1L, new BigDecimal("250.00"));

        assertEquals("ORD-001", dto.getNumero());
        assertEquals(Long.valueOf(1), dto.getUsuarioId());
        assertEquals(new BigDecimal("250.00"), dto.getTotal());
    }

    @Test
    public void testSetters() {
        OrdenDTO dto = new OrdenDTO();
        dto.setNumero("ORD-002");
        dto.setUsuarioId(2L);
        dto.setTotal(new BigDecimal("500.00"));

        assertEquals("ORD-002", dto.getNumero());
        assertEquals(Long.valueOf(2), dto.getUsuarioId());
        assertEquals(new BigDecimal("500.00"), dto.getTotal());
    }

    @Test
    public void testEqualsAndHashCode() {
        OrdenDTO o1 = new OrdenDTO("ORD-001", 1L, new BigDecimal("250.00"));
        OrdenDTO o2 = new OrdenDTO("ORD-001", 1L, new BigDecimal("250.00"));

        assertTrue(o1.equals(o2));
        assertEquals(o1.hashCode(), o2.hashCode());
    }

    @Test
    public void testToString() {
        OrdenDTO dto = new OrdenDTO("ORD-001", 1L, new BigDecimal("250.00"));
        String texto = dto.toString();

        assertTrue(texto.contains("ORD-001"));
        assertTrue(texto.contains("1"));
        assertTrue(texto.contains("250.00"));
    }
}

