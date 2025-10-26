package com.carrito.carrito_api.service;

import com.carrito.carrito_api.dto.OrdenDTO;
import com.carrito.carrito_api.entity.Orden;
import com.carrito.carrito_api.entity.Usuario;
import com.carrito.carrito_api.repository.OrdenRepository;
import com.carrito.carrito_api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrdenService {

    @Autowired
    private OrdenRepository ordenRepo;

    @Autowired
    private UsuarioRepository usuarioRepo;

    public List<Orden> listar(){
        return ordenRepo.findAll();
    }

    public Orden guardar(OrdenDTO dto){
        Usuario usuario = usuarioRepo.findById(dto.getUsuarioId()).orElseThrow();
        Orden orden = new Orden();
        orden.setNumero(dto.getNumero());
        orden.setFechaCreacion(LocalDateTime.now());
        orden.setTotal(dto.getTotal());
        orden.setUsuario(usuario);
        return ordenRepo.save(orden);
    }

    public void eliminar(Long id){
        ordenRepo.deleteById(id);
    }
}
