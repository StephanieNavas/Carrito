package com.carrito.carrito_api.controller;

import com.carrito.carrito_api.entity.Producto;
import com.carrito.carrito_api.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService service;

    @GetMapping
    public List<Producto> listar(){
        return service.listar();
    }

    @PostMapping
    public  Producto guardar(@RequestBody Producto producto){
        return service.guardar(producto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
