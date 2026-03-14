package com.ecommerce.productos.repository;

import com.ecommerce.productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repositorio JPA para operaciones CRUD sobre Producto
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Buscar por categoría (activos)
    List<Producto> findByCategoriaAndActivoTrue(String categoria);

    // Buscar activos
    List<Producto> findByActivoTrue();

    // Buscar por nombre (contiene, ignorando mayúsculas)
    List<Producto> findByNombreContainingIgnoreCaseAndActivoTrue(String nombre);

    // Buscar por rango de precio
    @Query("SELECT p FROM Producto p WHERE p.precio BETWEEN :min AND :max AND p.activo = true")
    List<Producto> findByRangoPrecio(
        @Param("min") BigDecimal precioMin,
        @Param("max") BigDecimal precioMax
    );

    // Verificar si existe por nombre
    boolean existsByNombreIgnoreCase(String nombre);
}
