package com.carrito.carrito_api.controller;

import com.carrito.carrito_api.dto.OrdenDTO;
import com.carrito.carrito_api.entity.Orden;
import com.carrito.carrito_api.service.OrdenService;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class OrdenControllerTest {

    @Mock
    private OrdenService ordenService;

    @InjectMocks
    private OrdenController ordenController;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testListar() {
        Orden o1 = new Orden();
        o1.setId(1L);
        o1.setNumero("ORD-001");

        Orden o2 = new Orden();
        o2.setId(2L);
        o2.setNumero("ORD-002");

        when(ordenService.listar()).thenReturn(Arrays.asList(o1, o2));

        List<Orden> resultado = ordenController.listar();

        assertEquals(2, resultado.size());
        assertEquals("ORD-001", resultado.get(0).getNumero());
        assertEquals("ORD-002", resultado.get(1).getNumero());
    }

    @Test
    public void testGuardar() {
        OrdenDTO dto = new OrdenDTO("ORD-003", 1L, new BigDecimal("200.00"));

        Orden orden = new Orden();
        orden.setId(3L);
        orden.setNumero("ORD-003");
        orden.setTotal(new BigDecimal("200.00"));

        when(ordenService.guardar(dto)).thenReturn(orden);

        Orden resultado = ordenController.guardar(dto);

        assertNotNull(resultado);
        assertEquals("ORD-003", resultado.getNumero());
        assertEquals(new BigDecimal("200.00"), resultado.getTotal());
    }

    @Test
    public void testEliminar() {
        Long id = 5L;

        ordenController.eliminar(id);

        verify(ordenService, times(1)).eliminar(id);
    }
}

