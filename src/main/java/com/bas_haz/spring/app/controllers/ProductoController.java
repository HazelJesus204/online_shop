package com.bas_haz.spring.app.controllers;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.bas_haz.spring.app.entities.Producto;
import com.bas_haz.spring.app.services.ProductoService;

@RestController//Indica que en esta clase vamos a manejar peticiones http rest
@RequestMapping("/producto")//define la ruta base del endpoint
public class ProductoController {
    @Autowired
    private ProductoService service;

    @GetMapping(value="")//Responde a la peticion get
    public List<Producto> obtenerProductos(){
        return service.obtenerTodos();
    }
    @GetMapping("/{id}")//obtenemos algo en especifico
    public Producto obtenerProductoPorId(@PathVariable Long id){
        return service.obtenerPorId(id);
    }
    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto){
        return service.guardar(producto);
    }
    @PutMapping("/{id}")
    public String actualizarProducto(@PathVariable Long id){
        return "Producto actualizado: "+ id;
    }
    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable Long id){
        return "Producto eliminado:"+id;
    }
}
