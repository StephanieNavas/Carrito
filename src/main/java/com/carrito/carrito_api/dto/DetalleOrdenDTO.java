package com.carrito.carrito_api.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetalleOrdenDTO {

    private Long id;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "la cantidadminima es 1")
    private Integer cantidad;

    @NotNull(message = "El precio es obligaroria")
    @DecimalMin(value = "0.01", message = "el precio no puede ser 0" )
    private BigDecimal precio;

    @NotNull(message = "id de producto es obligatorio")
    private Long productoId;

    @NotNull(message = "id de orden es obligatorio")
    private Long ordenId;
}
