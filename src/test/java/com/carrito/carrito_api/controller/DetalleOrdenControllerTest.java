package com.carrito.carrito_api.controller;

import com.carrito.carrito_api.dto.DetalleOrdenDTO;
import com.carrito.carrito_api.entity.DetalleOrden;
import com.carrito.carrito_api.service.DetalleOrdenService;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class DetalleOrdenControllerTest {

    @Mock
    private DetalleOrdenService service;

    @InjectMocks
    private DetalleOrdenController controller;

    private DetalleOrden detalle;

    @Before
    public void setUp() {
        detalle = new DetalleOrden();
        detalle.setId(1L);
        detalle.setCantidad(2);
        detalle.setPrecio(new BigDecimal("100.00")); // ✅ Usar String para precisión
    }

    @Test
    public void testListarPorOrden() {
        when(service.listar()).thenReturn(Arrays.asList(detalle));

        List<DetalleOrden> resultado = controller.listarPorOrden(1L);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals(new BigDecimal("100.00"), resultado.get(0).getPrecio()); // ✅ Acceder al elemento de la lista
        verify(service, times(1)).listar();
    }

    @Test
    public void testGuardar() {
        DetalleOrdenDTO dto = new DetalleOrdenDTO();
        dto.setCantidad(2);
        dto.setPrecio(new BigDecimal("100.00")); // ✅ Usar String para precisión
        dto.setProductoId(5L);
        dto.setOrdenId(3L);

        when(service.guardar(dto)).thenReturn(detalle);

        DetalleOrden resultado = controller.guardar(dto);

        assertNotNull(resultado);
        assertEquals(new BigDecimal("100.00"), resultado.getPrecio()); // ✅ Comparación correcta con BigDecimal
        verify(service, times(1)).guardar(dto);
    }

    @Test
    public void testEliminar() {
        Long id = 1L;

        controller.eliminar(id);

        verify(service, times(1)).eliminar(id);
    }
}

