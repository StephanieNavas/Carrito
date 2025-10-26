package com.carrito.carrito_api.dto;

import org.junit.Before;
import org.junit.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.util.Set;

import static org.junit.Assert.*;

public class UsuarioDTOTest {

    private Validator validator;

    @Before
    public void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    public void testUsuarioDTOValido() {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setNombre("Marisol");
        dto.setCoreo("marisol@gmail.com");
        dto.setContrasena("segura123");
        dto.setRol("ADMIN");

        Set<ConstraintViolation<UsuarioDTO>> violaciones = validator.validate(dto);
        assertTrue(violaciones.isEmpty());
    }

    @Test
    public void testNombreVacio() {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setNombre(""); // inválido
        dto.setCoreo("correo@ejemplo.com");
        dto.setContrasena("clave123");
        dto.setRol("USER");

        Set<ConstraintViolation<UsuarioDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("nombre")));
    }

    @Test
    public void testCorreoInvalido() {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setNombre("Luis");
        dto.setCoreo("correo-invalido"); // inválido
        dto.setContrasena("clave123");
        dto.setRol("USER");

        Set<ConstraintViolation<UsuarioDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("coreo")));
    }

    @Test
    public void testContrasenaCorta() {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setNombre("Ana");
        dto.setCoreo("ana@correo.com");
        dto.setContrasena("123"); // inválido
        dto.setRol("USER");

        Set<ConstraintViolation<UsuarioDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("contrasena")));
    }

    @Test
    public void testRolVacio() {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setNombre("Pedro");
        dto.setCoreo("pedro@correo.com");
        dto.setContrasena("clave123");
        dto.setRol(""); // inválido

        Set<ConstraintViolation<UsuarioDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("rol")));
    }
}
