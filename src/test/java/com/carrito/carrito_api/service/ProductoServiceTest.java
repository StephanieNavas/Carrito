package com.carrito.carrito_api.service;

import com.carrito.carrito_api.entity.Producto;
import com.carrito.carrito_api.repository.ProductoRepository;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class ProductoServiceTest {

    @Mock
    private ProductoRepository repo;

    @InjectMocks
    private ProductoService service;

    @Test
    public void testListar() {
        Producto p1 = new Producto();
        p1.setId(1L);
        p1.setNombre("Laptop");

        Producto p2 = new Producto();
        p2.setId(2L);
        p2.setNombre("Mouse");

        when(repo.findAll()).thenReturn(Arrays.asList(p1, p2));

        List<Producto> resultado = service.listar();

        assertEquals(2, resultado.size());
        assertEquals("Laptop", resultado.get(0).getNombre());
        assertEquals("Mouse", resultado.get(1).getNombre());
    }

    @Test
    public void testGuardar() {
        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Teclado");

        when(repo.save(any(Producto.class))).thenAnswer(inv -> inv.getArgument(0));

        Producto resultado = service.guardar(producto);

        assertNotNull(resultado);
        assertEquals("Teclado", resultado.getNombre());
    }

    @Test
    public void testEliminar() {
        Long id = 5L;

        // No se necesita configurar mocks para deleteById, solo verificar que se llama
        service.eliminar(id);

        verify(repo, times(1)).deleteById(id);
    }
}
