package com.project.producto.model;

// Importaciones de JPA para mapear la entidad con la base de datos
import jakarta.persistence.*;

// Importación de Lombok para generar automáticamente getters, setters, etc.
import lombok.Data;

// Indica que esta clase es una entidad de base de datos
@Entity

// Especifica el nombre de la tabla en la base de datos
@Table(name = "Categoria")

// Genera automáticamente métodos como getters, setters y toString
@Data
public class Categoria {

    // Define la clave primaria de la tabla
    @Id

    // Configura la generación automática del ID
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    // Columna correspondiente al ID de la categoría
    @Column(name = "id_categoria")
    private Integer id_categoria;

    // Columna que almacena el nombre de la categoría
    @Column(name = "nombre_categoria")
    private String nombre_categoria;
    

}