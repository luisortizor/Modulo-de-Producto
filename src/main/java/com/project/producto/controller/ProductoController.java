package com.project.producto.controller;

// Importa el modelo Producto
import com.project.producto.model.Producto;

// Importa el servicio que maneja la lógica de negocio de productos
import com.project.producto.services.ProductoService;

// Permite la inyección automática de dependencias
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;

// Importaciones de anotaciones para crear servicios REST
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Define esta clase como un controlador REST
@RestController

// Define la ruta base para los endpoints relacionados con productos
@RequestMapping("/producto")

@CrossOrigin("*")
public class ProductoController {
    
    // Inyección del servicio ProductoService
    @Autowired
    private ProductoService productoService;
    
    // Endpoint para registrar un nuevo producto
    @PostMapping("/nuevo")
    public Producto newProducto(@RequestBody Producto newProducto){
        return this.productoService.newProducto(newProducto);
    }
    
    // Endpoint para obtener la lista de todos los productos
    @GetMapping("/mostrar")
    public Iterable<Producto> getAll () {
        return productoService.getAll();
    }
    
    // Endpoint para modificar un producto existente
    @PostMapping(value="/modificar")
    public Producto updateProducto(@RequestBody Producto producto) {
        return this.productoService.modifyProducto(producto);
    }
    
    // Endpoint para eliminar un producto usando su ID
    @PostMapping("delete/{id}")
    public void deleteProducto (@PathVariable Long id){
        this.productoService.deleteProducto(id);
    } 
}