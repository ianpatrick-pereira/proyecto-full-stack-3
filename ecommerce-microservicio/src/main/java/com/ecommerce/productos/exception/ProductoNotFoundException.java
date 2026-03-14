package com.ecommerce.productos.exception;

/**
 * Excepción para cuando un producto no es encontrado
 */
public class ProductoNotFoundException extends RuntimeException {
    public ProductoNotFoundException(Long id) {
        super("Producto no encontrado con ID: " + id);
    }
}
