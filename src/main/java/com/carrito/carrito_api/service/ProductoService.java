package com.carrito.carrito_api.service;

import com.carrito.carrito_api.entity.Producto;
import com.carrito.carrito_api.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {
    @Autowired
    private ProductoRepository repo;

    public List<Producto> listar(){
        return repo.findAll();
    }

    public Producto guardar(Producto producto){
        return repo.save(producto);
    }

    public void eliminar(Long id){
        repo.deleteById(id);
    }
}
