package com.ecommerce.productos.service;

import com.ecommerce.productos.dto.ProductoRequestDTO;
import com.ecommerce.productos.dto.ProductoResponseDTO;
import com.ecommerce.productos.exception.ProductoNotFoundException;
import com.ecommerce.productos.model.Producto;
import com.ecommerce.productos.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Capa de Servicio - Lógica de Negocio del Microservicio de Productos
 */
@Service
@Transactional
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // =====================================================================
    // CREAR PRODUCTO
    // =====================================================================
    public ProductoResponseDTO crearProducto(ProductoRequestDTO request) {
        // Validar que no exista un producto con el mismo nombre
        if (productoRepository.existsByNombreIgnoreCase(request.getNombre())) {
            throw new IllegalArgumentException(
                "Ya existe un producto con el nombre: " + request.getNombre()
            );
        }
        Producto producto = mapToEntity(request);
        Producto guardado = productoRepository.save(producto);
        return mapToDTO(guardado);
    }

    // =====================================================================
    // OBTENER TODOS LOS PRODUCTOS
    // =====================================================================
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> obtenerTodosLosProductos() {
        return productoRepository.findByActivoTrue()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // =====================================================================
    // OBTENER PRODUCTO POR ID
    // =====================================================================
    @Transactional(readOnly = true)
    public ProductoResponseDTO obtenerProductoPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        return mapToDTO(producto);
    }

    // =====================================================================
    // ACTUALIZAR PRODUCTO
    // =====================================================================
    public ProductoResponseDTO actualizarProducto(Long id, ProductoRequestDTO request) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));

        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setCategoria(request.getCategoria());
        producto.setImagenUrl(request.getImagenUrl());

        return mapToDTO(productoRepository.save(producto));
    }

    // =====================================================================
    // ELIMINAR PRODUCTO (lógico)
    // =====================================================================
    public void eliminarProducto(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        producto.setActivo(false);
        productoRepository.save(producto);
    }

    // =====================================================================
    // BUSCAR POR CATEGORÍA
    // =====================================================================
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> buscarPorCategoria(String categoria) {
        return productoRepository.findByCategoriaAndActivoTrue(categoria)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // =====================================================================
    // BUSCAR POR NOMBRE
    // =====================================================================
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCaseAndActivoTrue(nombre)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // =====================================================================
    // BUSCAR POR RANGO DE PRECIO
    // =====================================================================
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> buscarPorRangoPrecio(BigDecimal min, BigDecimal max) {
        return productoRepository.findByRangoPrecio(min, max)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // =====================================================================
    // MAPPERS PRIVADOS
    // =====================================================================
    private Producto mapToEntity(ProductoRequestDTO dto) {
        return Producto.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
                .categoria(dto.getCategoria())
                .imagenUrl(dto.getImagenUrl())
                .activo(true)
                .build();
    }

    private ProductoResponseDTO mapToDTO(Producto producto) {
        return ProductoResponseDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .descripcion(producto.getDescripcion())
                .precio(producto.getPrecio())
                .stock(producto.getStock())
                .categoria(producto.getCategoria())
                .imagenUrl(producto.getImagenUrl())
                .activo(producto.getActivo())
                .fechaCreacion(producto.getFechaCreacion())
                .fechaActualizacion(producto.getFechaActualizacion())
                .build();
    }
}
