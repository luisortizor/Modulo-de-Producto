package com.project.producto.services;

// Importa el modelo Producto
import com.project.producto.model.Producto;

// Define la interfaz del servicio para manejar la lógica de negocio de productos
public interface ProductoService {

    // Método para registrar un nuevo producto
    Producto newProducto (Producto newProducto);

    // Método para obtener todos los productos
    Iterable<Producto> getAll();

    // Método para modificar un producto existente
    Producto modifyProducto (Producto producto);

    // Método para eliminar un producto mediante su ID
    // Boolean deleteProducto (Long id_producto);
    
    public void deleteProducto (Long id_producto);
}