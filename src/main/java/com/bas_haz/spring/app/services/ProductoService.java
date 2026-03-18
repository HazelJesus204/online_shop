package com.bas_haz.spring.app.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.bas_haz.spring.app.entities.Producto;
import com.bas_haz.spring.app.repositories.ProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repository;

    public Producto guardar(Producto producto){
        return repository.save(producto);
    }

    public List<Producto> obtenerTodos(){//Ya lo tiene por defecto jpa
        return repository.findAll();
    }

    public Producto obtenerPorId(Long id){
        return repository.findById(id).orElse(null);
    }
}
