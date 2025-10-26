package com.carrito.carrito_api.service;

import com.carrito.carrito_api.dto.DetalleOrdenDTO;
import com.carrito.carrito_api.entity.DetalleOrden;
import com.carrito.carrito_api.entity.Producto;
import com.carrito.carrito_api.entity.Orden;
import com.carrito.carrito_api.repository.DetalleOrdenRepository;
import com.carrito.carrito_api.repository.ProductoRepository;
import com.carrito.carrito_api.repository.OrdenRepository;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.List;
import java.util.ArrayList;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class DetalleOrdenServiceTest {

    @Mock
    private DetalleOrdenRepository detalleRepo;

    @Mock
    private ProductoRepository productoRepo;

    @Mock
    private OrdenRepository ordenRepo;

    @InjectMocks
    private DetalleOrdenService service;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testGuardarDetalleOrden() {
        DetalleOrdenDTO dto = new DetalleOrdenDTO(1L, 2, new BigDecimal(100.0), 10L, 20L);

        Producto producto = new Producto();
        producto.setId(10L);

        Orden orden = new Orden();
        orden.setId(20L);

        DetalleOrden detalleEsperado = new DetalleOrden();
        detalleEsperado.setId(1L);
        detalleEsperado.setCantidad(2);
        detalleEsperado.setPrecio(new BigDecimal(100.0));
        detalleEsperado.setProducto(producto);
        detalleEsperado.setOrden(orden);

        when(productoRepo.findById(10L)).thenReturn(Optional.of(producto));
        when(ordenRepo.findById(20L)).thenReturn(Optional.of(orden));
        when(detalleRepo.save(any(DetalleOrden.class))).thenReturn(detalleEsperado);

        DetalleOrden resultado = service.guardar(dto);

        assertNotNull(resultado);
        assertEquals(Integer.valueOf(2), resultado.getCantidad());
        assertEquals(Double.valueOf(100.0), resultado.getPrecio());
        assertEquals(producto, resultado.getProducto());
        assertEquals(orden, resultado.getOrden());
    }

    @Test(expected = RuntimeException.class)
    public void testGuardarProductoNoEncontrado() {
        DetalleOrdenDTO dto = new DetalleOrdenDTO(1L, 2, new BigDecimal( 100.0), 99L, 20L);

        when(productoRepo.findById(99L)).thenReturn(Optional.empty());

        service.guardar(dto);
    }

    @Test(expected = RuntimeException.class)
    public void testGuardarOrdenNoEncontrada() {
        DetalleOrdenDTO dto = new DetalleOrdenDTO(1L, 2, new BigDecimal(100.0), 10L, 99L);

        Producto producto = new Producto();
        producto.setId(10L);

        when(productoRepo.findById(10L)).thenReturn(Optional.of(producto));
        when(ordenRepo.findById(99L)).thenReturn(Optional.empty());

        service.guardar(dto);
    }

    @Test
    public void testListar() {
        List<DetalleOrden> lista = new ArrayList<>();
        lista.add(new DetalleOrden());
        lista.add(new DetalleOrden());

        when(detalleRepo.findAll()).thenReturn(lista);

        List<DetalleOrden> resultado = service.listar();

        assertEquals(2, resultado.size());
    }

    @Test
    public void testEliminar() {
        Long id = 5L;
        service.eliminar(id);
        verify(detalleRepo, times(1)).deleteById(id);
    }
}
