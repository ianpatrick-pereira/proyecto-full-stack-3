package com.ecommerce.productos.controller;

import com.ecommerce.productos.dto.ApiResponseDTO;
import com.ecommerce.productos.dto.ProductoRequestDTO;
import com.ecommerce.productos.dto.ProductoResponseDTO;
import com.ecommerce.productos.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * ======================================================
 *  Controlador REST - Microservicio de Productos
 *  Base URL: /api/v1/productos
 * ======================================================
 *
 * ENDPOINTS DISPONIBLES:
 *  GET    /api/v1/productos              → Listar todos los productos
 *  POST   /api/v1/productos              → Crear un nuevo producto
 *  GET    /api/v1/productos/{id}         → Obtener producto por ID
 *  PUT    /api/v1/productos/{id}         → Actualizar producto
 *  DELETE /api/v1/productos/{id}         → Eliminar producto (lógico)
 *  GET    /api/v1/productos/buscar?nombre= → Buscar por nombre
 *  GET    /api/v1/productos/categoria/{cat} → Filtrar por categoría
 */
@RestController
@RequestMapping("/api/v1/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // =====================================================================
    // GET /api/v1/productos
    // Retorna lista completa de productos activos en formato JSON
    // =====================================================================
    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<ProductoResponseDTO>>> obtenerTodos() {
        List<ProductoResponseDTO> productos = productoService.obtenerTodosLosProductos();
        return ResponseEntity.ok(
            ApiResponseDTO.success("Productos obtenidos exitosamente", productos)
        );
    }

    // =====================================================================
    // GET /api/v1/productos/{id}
    // Retorna un producto específico por su ID
    // =====================================================================
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<ProductoResponseDTO>> obtenerPorId(@PathVariable Long id) {
        ProductoResponseDTO producto = productoService.obtenerProductoPorId(id);
        return ResponseEntity.ok(
            ApiResponseDTO.success("Producto encontrado", producto)
        );
    }

    // =====================================================================
    // POST /api/v1/productos
    // Crea un nuevo producto. Requiere body JSON válido.
    // Retorna 201 Created con el producto creado.
    // =====================================================================
    @PostMapping
    public ResponseEntity<ApiResponseDTO<ProductoResponseDTO>> crearProducto(
            @Valid @RequestBody ProductoRequestDTO request) {
        ProductoResponseDTO nuevo = productoService.crearProducto(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success("Producto creado exitosamente", nuevo));
    }

    // =====================================================================
    // PUT /api/v1/productos/{id}
    // Actualiza un producto existente por su ID
    // =====================================================================
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<ProductoResponseDTO>> actualizarProducto(
            @PathVariable Long id,
            @Valid @RequestBody ProductoRequestDTO request) {
        ProductoResponseDTO actualizado = productoService.actualizarProducto(id, request);
        return ResponseEntity.ok(
            ApiResponseDTO.success("Producto actualizado exitosamente", actualizado)
        );
    }

    // =====================================================================
    // DELETE /api/v1/productos/{id}
    // Elimina lógicamente un producto (lo marca como inactivo)
    // =====================================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Void>> eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.ok(
            ApiResponseDTO.success("Producto eliminado exitosamente", null)
        );
    }

    // =====================================================================
    // GET /api/v1/productos/buscar?nombre=laptop
    // Búsqueda de productos por nombre (parcial, case-insensitive)
    // =====================================================================
    @GetMapping("/buscar")
    public ResponseEntity<ApiResponseDTO<List<ProductoResponseDTO>>> buscarPorNombre(
            @RequestParam String nombre) {
        List<ProductoResponseDTO> productos = productoService.buscarPorNombre(nombre);
        return ResponseEntity.ok(
            ApiResponseDTO.success("Búsqueda completada: " + productos.size() + " resultados", productos)
        );
    }

    // =====================================================================
    // GET /api/v1/productos/categoria/{categoria}
    // Filtra productos por categoría
    // =====================================================================
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<ApiResponseDTO<List<ProductoResponseDTO>>> buscarPorCategoria(
            @PathVariable String categoria) {
        List<ProductoResponseDTO> productos = productoService.buscarPorCategoria(categoria);
        return ResponseEntity.ok(
            ApiResponseDTO.success("Productos en categoría '" + categoria + "'", productos)
        );
    }

    // =====================================================================
    // GET /api/v1/productos/precio?min=100&max=500
    // Filtra productos por rango de precio
    // =====================================================================
    @GetMapping("/precio")
    public ResponseEntity<ApiResponseDTO<List<ProductoResponseDTO>>> buscarPorRangoPrecio(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        List<ProductoResponseDTO> productos = productoService.buscarPorRangoPrecio(min, max);
        return ResponseEntity.ok(
            ApiResponseDTO.success(
                "Productos entre $" + min + " y $" + max, productos
            )
        );
    }
}
