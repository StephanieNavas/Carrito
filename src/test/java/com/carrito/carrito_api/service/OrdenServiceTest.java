package com.carrito.carrito_api.service;

import com.carrito.carrito_api.dto.OrdenDTO;
import com.carrito.carrito_api.entity.Orden;
import com.carrito.carrito_api.entity.Usuario;
import com.carrito.carrito_api.repository.OrdenRepository;
import com.carrito.carrito_api.repository.UsuarioRepository;
import com.carrito.carrito_api.service.OrdenService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class OrdenServiceTest {

    @Mock
    private OrdenRepository ordenRepo;

    @Mock
    private UsuarioRepository usuarioRepo;

    @InjectMocks
    private OrdenService ordenService;

    @Test
    public void testGuardarOrden() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Marisol");

        OrdenDTO dto = new OrdenDTO();
        dto.setNumero("ORD-001");
        dto.setUsuarioId(1L);
        dto.setTotal(new BigDecimal("150.00")); // ✅ Usar String para precisión

        when(usuarioRepo.findById(1L)).thenReturn(Optional.of(usuario));
        when(ordenRepo.save(any(Orden.class))).thenAnswer(inv -> inv.getArgument(0));

        Orden resultado = ordenService.guardar(dto);

        assertNotNull(resultado);
        assertEquals("ORD-001", resultado.getNumero());
        assertEquals(new BigDecimal("150.00"), resultado.getTotal()); // ✅ Comparación directa
        assertEquals("Marisol", resultado.getUsuario().getNombre());
    }
}

