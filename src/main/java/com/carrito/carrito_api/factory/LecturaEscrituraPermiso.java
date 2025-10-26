package com.carrito.carrito_api.factory;

public class LecturaEscrituraPermiso implements Permiso {
    @Override
    public String getDescripcion() {
        return "Permiso de lectura y escritura";
    }

    @Override
    public boolean puedeLeer() {
        return true;
    }

    @Override
    public boolean puedeEscribir() {
        return true;
    }
}
