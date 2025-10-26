package com.carrito.carrito_api.controller;

import com.carrito.carrito_api.dto.OrdenDTO;
import com.carrito.carrito_api.entity.Orden;
import com.carrito.carrito_api.service.OrdenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {

    @Autowired
    private OrdenService service;

    @GetMapping
    public List<Orden> listar(){
        return service.listar();
    }

    @PostMapping
    public Orden guardar(@RequestBody @Valid OrdenDTO dto){
        return service.guardar(dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
