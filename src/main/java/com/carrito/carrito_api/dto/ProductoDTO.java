package com.carrito.carrito_api.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDTO {
    @NotBlank
    private String nombre;

    private String descripcion;

    @DecimalMin(value = "0.01", message = "EL presio debe de ser mayor a 0")
    private BigDecimal precio;

    @Min(value = 0, message = "El stock no puede ser menor a 0 ")
    private Integer stock;

    private String categoria;
}
