package com.carrito.carrito_api.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.Assert.*;

public class DetalleOrdenDTOTest {

    private Validator validator;

    @Before
    public void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    public void testDTOValido() {
        DetalleOrdenDTO dto = new DetalleOrdenDTO(1L, 2, new BigDecimal("50.00"), 10L, 20L);

        Set<ConstraintViolation<DetalleOrdenDTO>> violaciones = validator.validate(dto);
        assertTrue(violaciones.isEmpty());
    }

    @Test
    public void testCantidadNula() {
        DetalleOrdenDTO dto = new DetalleOrdenDTO(1L, null, new BigDecimal("50.00"), 10L, 20L);

        Set<ConstraintViolation<DetalleOrdenDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("cantidad")));
    }

    @Test
    public void testCantidadMenorA1() {
        DetalleOrdenDTO dto = new DetalleOrdenDTO(1L, 0, new BigDecimal("50.00"), 10L, 20L);

        Set<ConstraintViolation<DetalleOrdenDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("cantidad")));
    }

    @Test
    public void testPrecioNulo() {
        DetalleOrdenDTO dto = new DetalleOrdenDTO(1L, 2, null, 10L, 20L);

        Set<ConstraintViolation<DetalleOrdenDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("precio")));
    }

    @Test
    public void testPrecioInvalido() {
        DetalleOrdenDTO dto = new DetalleOrdenDTO(1L, 2, BigDecimal.ZERO, 10L, 20L);

        Set<ConstraintViolation<DetalleOrdenDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("precio")));
    }

    @Test
    public void testProductoIdNulo() {
        DetalleOrdenDTO dto = new DetalleOrdenDTO(1L, 2, new BigDecimal("50.00"), null, 20L);

        Set<ConstraintViolation<DetalleOrdenDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("productoId")));
    }

    @Test
    public void testOrdenIdNulo() {
        DetalleOrdenDTO dto = new DetalleOrdenDTO(1L, 2, new BigDecimal("50.00"), 10L, null);

        Set<ConstraintViolation<DetalleOrdenDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("ordenId")));
    }
}

