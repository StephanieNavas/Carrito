package com.carrito.carrito_api.repository;

import com.carrito.carrito_api.entity.DetalleOrden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleOrdenRepository  extends JpaRepository<DetalleOrden, Long>{
}
