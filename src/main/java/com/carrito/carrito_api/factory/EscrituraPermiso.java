package com.carrito.carrito_api.factory;

public class EscrituraPermiso implements Permiso {
    @Override
    public String getDescripcion() {
        return "Permiso de solo escritura";
    }

    @Override
    public boolean puedeLeer() {
        return false;
    }

    @Override
    public boolean puedeEscribir() {
        return true;
    }
}
