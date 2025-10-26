package com.carrito.carrito_api.service;

import com.carrito.carrito_api.entity.Usuario;
import com.carrito.carrito_api.repository.UsuarioRepository;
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
public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repo;

    @InjectMocks
    private UsuarioService service;

    @Test
    public void testListar() {
        Usuario u1 = new Usuario();
        u1.setId(1L);
        u1.setNombre("Ana");

        Usuario u2 = new Usuario();
        u2.setId(2L);
        u2.setNombre("Luis");

        when(repo.findAll()).thenReturn(Arrays.asList(u1, u2));

        List<Usuario> resultado = service.listar();

        assertEquals(2, resultado.size());
        assertEquals("Ana", resultado.get(0).getNombre());
        assertEquals("Luis", resultado.get(1).getNombre());
    }

    @Test
    public void testGuardar() {
        Usuario usuario = new Usuario();
        usuario.setId(3L);
        usuario.setNombre("Carlos");

        when(repo.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));

        Usuario resultado = service.guardar(usuario);

        assertNotNull(resultado);
        assertEquals("Carlos", resultado.getNombre());
    }

    @Test
    public void testEliminar() {
        Long id = 10L;

        service.eliminar(id);

        verify(repo, times(1)).deleteById(id);
    }
}
