package com.carrito.carrito_api.controller;

import com.carrito.carrito_api.dto.DetalleOrdenDTO;
import com.carrito.carrito_api.entity.DetalleOrden;
import com.carrito.carrito_api.service.DetalleOrdenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/detalles")
public class DetalleOrdenController {

    @Autowired
    private DetalleOrdenService service;

    @GetMapping("/orden/{id}")
    public List<DetalleOrden> listarPorOrden(@PathVariable Long id) {
        return service.listar();
    }

    @PostMapping
    public DetalleOrden guardar(@RequestBody @Valid DetalleOrdenDTO dto) {
        return service.guardar(dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}