package com.carrito.carrito_api.service;

import com.carrito.carrito_api.entity.Usuario;
import com.carrito.carrito_api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repo;
    public List<Usuario> listar(){
        return repo.findAll();
    }

    public Usuario guardar(Usuario usuario){
        return repo.save(usuario);
    }

    public void eliminar(Long id){
        repo.deleteById(id);
    }
}
