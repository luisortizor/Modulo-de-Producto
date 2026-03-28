package com.project.producto.services;


// Importa el modelo Producto
import com.project.producto.model.Producto;

// Importa el repositorio para acceder a la base de datos
import com.project.producto.repository.ProductoRepository;

// Importa Optional para manejar valores que pueden no existir
import java.util.Optional;

// Permite la inyección automática de dependencias
import org.springframework.beans.factory.annotation.Autowired;

// Indica que esta clase es un servicio de Spring
import org.springframework.stereotype.Service;

// Define esta clase como un servicio dentro de Spring
@Service
public class ProductoServiceImpl implements ProductoService{
    
    // Inyección del repositorio de productos
    @Autowired
    private ProductoRepository productoRepository;

    // Método para guardar un nuevo producto en la base de datos
    @Override
    public Producto newProducto(Producto newProducto) {
        return productoRepository.save(newProducto);
    }

    // Método para obtener todos los productos registrados
    @Override
    public Iterable<Producto> getAll() {
        return this.productoRepository.findAll();
    }

    // Método para modificar los datos de un producto existente
    @Override
    public Producto modifyProducto(Producto producto) {
           
        // Busca el producto en la base de datos por su ID
        Optional<Producto> productoEncontrado= this.productoRepository.findById(producto.getId_producto());

        // Verifica si el producto existe
        if(productoEncontrado.get()!=null){

            // Actualiza los datos del producto
            productoEncontrado.get().setNombre_producto(producto.getNombre_producto());
            productoEncontrado.get().setDescripcion(producto.getDescripcion());
            productoEncontrado.get().setPrecio(producto.getPrecio());
            productoEncontrado.get().setStock(producto.getStock());
            productoEncontrado.get().setImagen_url(producto.getImagen_url());
            productoEncontrado.get().setCategoria(producto.getCategoria()); 

            // Guarda los cambios en la base de datos
            return this.newProducto(productoEncontrado.get());
        }
        
        // Retorna null si el producto no existe
        return null;
    }

    // Método para eliminar un producto por su ID
    @Override
    //public Boolean deleteProducto(Long id_producto) {

        // Elimina el producto de la base de datos
        //this.productoRepository.deleteById(id_producto);

        // Retorna true si la operación se ejecuta
        //return true;
    //}
    
    public void deleteProducto (Long id_producto) {
        this.productoRepository.deleteById(id_producto);
    }
    
}