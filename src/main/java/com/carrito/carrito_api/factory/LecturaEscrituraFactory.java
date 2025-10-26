package com.carrito.carrito_api.factory;

public class LecturaEscrituraFactory extends PermisoFactory {
    @Override
    public Permiso crearPermiso() {
        return new LecturaEscrituraPermiso();
    }
}
