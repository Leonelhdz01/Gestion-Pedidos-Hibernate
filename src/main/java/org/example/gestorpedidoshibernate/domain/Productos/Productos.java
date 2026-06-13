package org.example.gestorpedidoshibernate.domain.Productos;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;

/**
 * Representa la entidad Productos en el sistema.
 * Esta clase se utiliza para mapear la tabla "productos" en la base de datos.
 */
@Data
@Entity
@Table(name = "productos")
public class Productos implements Serializable {
    /**
     * Identificador único para cada producto, generado automáticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    /**
     * Nombre del producto.
     */
    @Column(name = "mombreProducto")
    private String nombreProducto;
    /**
     * Precio del producto.
     */
    @Column(name = "precio")
    private Double precio;
    /**
     * Cantidad disponible del producto.
     */
    @Column(name = "cantDisponible")
    private Integer cantDisponible;

    /**
     * Devuelve una representación en cadena del producto (en este caso, el nombre del producto).
     *
     * @return Nombre del producto.
     */
    @Override
    public String toString() {

        return nombreProducto;
    }

}
