package com.project.producto.model;

// Importaciones de JPA para mapear la entidad con la base de datos
import jakarta.persistence.*;

// Importación de Lombok para generar automáticamente getters, setters, etc.
import lombok.Data;

// Importación para manejar valores numéricos decimales
import java.math.BigDecimal;

// Indica que esta clase es una entidad de base de datos
@Entity

// Especifica el nombre de la tabla en la base de datos
@Table(name = "producto")

// Genera automáticamente métodos como getters, setters, toString, etc.
@Data
public class Producto {

    // Define la clave primaria de la tabla
    @Id

    // Configura la generación automática del ID
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    // Columna correspondiente al ID del producto
    @Column(name = "id_producto")
    private Long id_producto;

    // Columna que almacena el nombre del producto
    @Column(name = "nombre_producto", length = 50)
    private String nombre_producto;

    // Columna que almacena la descripción del producto
    @Column(name = "descripcion", unique = true)
    private String descripcion;

    // Columna que almacena el precio de venta
    @Column(name = "precio")
    private BigDecimal precio;
    
    // Columna que almacena la cantidad disponible en stock
    @Column(name = "stock")
    private Integer stock;

    // Columna que almacena la URL de la imagen del producto
    @Column(name = "imagen_url", nullable = false)
    private String imagen_url;

    // Relación muchos a uno con la tabla categoria
    @ManyToOne
    // Columna que representa la llave foránea hacia categoria
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;
}