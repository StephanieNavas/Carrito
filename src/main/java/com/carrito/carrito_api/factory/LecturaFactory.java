package com.carrito.carrito_api.factory;

public class LecturaFactory extends PermisoFactory {
    @Override
    public Permiso crearPermiso() {
        return new LecturaPermiso();
    }
}