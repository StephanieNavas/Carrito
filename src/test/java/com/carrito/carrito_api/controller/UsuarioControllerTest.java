package com.carrito.carrito_api.controller;

import com.carrito.carrito_api.entity.Usuario;
import com.carrito.carrito_api.service.UsuarioService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@WebMvcTest(UsuarioController.class)
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UsuarioService service;

    private ObjectMapper objectMapper;

    @Before
    public void setup() {
        objectMapper = new ObjectMapper();
    }

    @Test
    public void testListar() throws Exception {
        Usuario u1 = new Usuario();
        u1.setId(1L);
        u1.setNombre("Ana");

        Usuario u2 = new Usuario();
        u2.setId(2L);
        u2.setNombre("Luis");

        Mockito.when(service.listar()).thenReturn(Arrays.asList(u1, u2));

        mockMvc.perform(get("/api/usuarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nombre").value("Ana"))
                .andExpect(jsonPath("$[1].nombre").value("Luis"));
    }

    @Test
    public void testGuardar() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setId(3L);
        usuario.setNombre("Carlos");

        Mockito.when(service.guardar(any(Usuario.class))).thenReturn(usuario);

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(usuario)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Carlos"));
    }

    @Test
    public void testEliminar() throws Exception {
        Long id = 10L;

        mockMvc.perform(delete("/api/usuarios/{id}", id))
                .andExpect(status().isOk());

        Mockito.verify(service, Mockito.times(1)).eliminar(id);
    }
}
