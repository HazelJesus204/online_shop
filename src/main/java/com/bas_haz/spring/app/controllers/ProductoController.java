package com.bas_haz.spring.app.controllers;
import org.springframework.web.bind.annotation.*;

@RestController//Indica que en esta clase vamos a manejar peticiones http rest
@RequestMapping("/producto")//define la ruta base del endpoint
public class ProductoController {
    @GetMapping//Responde a la peticion get
    public String obtenerProductos(){
        return "Lista de productos";
    }
    @GetMapping("/{id}")//obtenemos algo en especifico
    public String obtenerProductoPorId(@PathVariable Long id){
        return "Producto con id: " +id;
    }
    @PostMapping
    public String crearProducto(){
        return "Producto creado";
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
