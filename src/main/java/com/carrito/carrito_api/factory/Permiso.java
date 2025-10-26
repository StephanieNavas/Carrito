package com.carrito.carrito_api.factory;

public interface Permiso {
    String getDescripcion();
    boolean puedeLeer();
    boolean puedeEscribir();
}