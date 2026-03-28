package com.project.producto.repository;

// Importa la entidad Producto
import com.project.producto.model.Producto;

// Importa la interfaz JpaRepository para manejar operaciones CRUD
import org.springframework.data.jpa.repository.JpaRepository;

// Define el repositorio para la entidad Producto
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    // JpaRepository proporciona métodos automáticos como:
    // save(), findAll(), findById(), deleteById(), etc.
    
}