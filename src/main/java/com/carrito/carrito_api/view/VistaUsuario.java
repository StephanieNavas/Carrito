package com.carrito.carrito_api.view;
import lombok.Data;

@Data
public class VistaUsuario {
    private Long id;
    private String nombre;
    private String rol;

    public VistaUsuario(Long id, String nombre, String rol){
        this.id = id;
        this.nombre = nombre;
        this.rol = rol;
    }
}
