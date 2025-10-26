package com.carrito.carrito_api.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdenDTO {

    @NotBlank
    private String numero;

    @NotNull
    private Long UsuarioId;

    @NotNull
    private BigDecimal total;
}
