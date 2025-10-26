package com.carrito.carrito_api.dto;

import jakarta.validation.constraints.*;
import  lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
    @NotBlank
    private String nombre;

    @Email
    private String coreo;

    @Size(min = 6)
    private String contrasena;

    @NotBlank
    private String rol;
}
