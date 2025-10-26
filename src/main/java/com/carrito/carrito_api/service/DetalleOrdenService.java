package com.carrito.carrito_api.service;

import com.carrito.carrito_api.dto.DetalleOrdenDTO;
import com.carrito.carrito_api.entity.DetalleOrden;
import com.carrito.carrito_api.entity.Producto;
import com.carrito.carrito_api.entity.Orden;
import com.carrito.carrito_api.repository.DetalleOrdenRepository;
import com.carrito.carrito_api.repository.ProductoRepository;
import com.carrito.carrito_api.repository.OrdenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleOrdenService {

    @Autowired
    private DetalleOrdenRepository detalleRepo;

    @Autowired
    private ProductoRepository productoRepo;

    @Autowired
    private OrdenRepository ordenRepo;

    public List<DetalleOrden> listar() {
        return detalleRepo.findAll();
    }

    public DetalleOrden guardar(DetalleOrdenDTO dto) {
        Producto producto = productoRepo.findById(dto.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Orden orden = ordenRepo.findById(dto.getOrdenId())
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));

        DetalleOrden detalle = new DetalleOrden();
        detalle.setCantidad(dto.getCantidad());
        detalle.setPrecio(dto.getPrecio());
        detalle.setProducto(producto);
        detalle.setOrden(orden);

        return detalleRepo.save(detalle);
    }

    public void eliminar(Long id) {
        detalleRepo.deleteById(id);
    }
}