package com.carrito.carrito_api.factory;

public class EscrituraFactory extends PermisoFactory {
    @Override
    public Permiso crearPermiso() {
        return new EscrituraPermiso();
    }
}