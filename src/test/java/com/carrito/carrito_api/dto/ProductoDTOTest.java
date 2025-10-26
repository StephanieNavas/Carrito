package com.carrito.carrito_api.dto;

import org.junit.Before;
import org.junit.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.Assert.*;

public class ProductoDTOTest {

    private Validator validator;

    @Before
    public void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    public void testProductoDTOValido() {
        ProductoDTO dto = new ProductoDTO();
        dto.setNombre("Laptop");
        dto.setDescripcion("Portátil de alto rendimiento");
        dto.setPrecio(new BigDecimal("999.99"));
        dto.setStock(10);
        dto.setCategoria("Electrónica");

        Set<ConstraintViolation<ProductoDTO>> violaciones = validator.validate(dto);
        assertTrue(violaciones.isEmpty());
    }

    @Test
    public void testNombreVacio() {
        ProductoDTO dto = new ProductoDTO();
        dto.setNombre(""); // inválido
        dto.setPrecio(new BigDecimal("100.00"));
        dto.setStock(5);

        Set<ConstraintViolation<ProductoDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("nombre")));
    }

    @Test
    public void testPrecioMenorA0_01() {
        ProductoDTO dto = new ProductoDTO();
        dto.setNombre("Mouse");
        dto.setPrecio(new BigDecimal("0.00")); // inválido
        dto.setStock(5);

        Set<ConstraintViolation<ProductoDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("precio")));
    }

    @Test
    public void testStockNegativo() {
        ProductoDTO dto = new ProductoDTO();
        dto.setNombre("Teclado");
        dto.setPrecio(new BigDecimal("50.00"));
        dto.setStock(-1); // inválido

        Set<ConstraintViolation<ProductoDTO>> violaciones = validator.validate(dto);
        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream().anyMatch(v -> v.getPropertyPath().toString().equals("stock")));
    }
}
