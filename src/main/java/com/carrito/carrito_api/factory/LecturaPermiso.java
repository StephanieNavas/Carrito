package com.carrito.carrito_api.factory;

public class LecturaPermiso implements Permiso {
    @Override
    public String getDescripcion() {
        return "Permiso de solo lectura";
    }

    @Override
    public boolean puedeLeer() {
        return true;
    }

    @Override
    public boolean puedeEscribir() {
        return false;
    }
}
