package com.ecommerce.productos;

import com.ecommerce.productos.dto.ProductoRequestDTO;
import com.ecommerce.productos.dto.ProductoResponseDTO;
import com.ecommerce.productos.exception.ProductoNotFoundException;
import com.ecommerce.productos.model.Producto;
import com.ecommerce.productos.repository.ProductoRepository;
import com.ecommerce.productos.service.ProductoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias del Microservicio de Productos
 */
@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository repository;

    @InjectMocks
    private ProductoService service;

    private Producto productoSample;
    private ProductoRequestDTO requestSample;

    @BeforeEach
    void setUp() {
        productoSample = Producto.builder()
            .id(1L)
            .nombre("Laptop Test")
            .descripcion("Descripción de prueba")
            .precio(new BigDecimal("999.99"))
            .stock(10)
            .categoria("Electrónica")
            .activo(true)
            .fechaCreacion(LocalDateTime.now())
            .fechaActualizacion(LocalDateTime.now())
            .build();

        requestSample = ProductoRequestDTO.builder()
            .nombre("Laptop Test")
            .descripcion("Descripción de prueba")
            .precio(new BigDecimal("999.99"))
            .stock(10)
            .categoria("Electrónica")
            .build();
    }

    @Test
    void deberiaObtenerTodosLosProductos() {
        when(repository.findByActivoTrue()).thenReturn(List.of(productoSample));

        List<ProductoResponseDTO> result = service.obtenerTodosLosProductos();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getNombre()).isEqualTo("Laptop Test");
        verify(repository).findByActivoTrue();
    }

    @Test
    void deberiaCrearProductoExitosamente() {
        when(repository.existsByNombreIgnoreCase(any())).thenReturn(false);
        when(repository.save(any(Producto.class))).thenReturn(productoSample);

        ProductoResponseDTO result = service.crearProducto(requestSample);

        assertThat(result).isNotNull();
        assertThat(result.getNombre()).isEqualTo("Laptop Test");
        assertThat(result.getPrecio()).isEqualByComparingTo(new BigDecimal("999.99"));
    }

    @Test
    void deberiaLanzarExcepcionAlCrearProductoDuplicado() {
        when(repository.existsByNombreIgnoreCase(any())).thenReturn(true);

        assertThatThrownBy(() -> service.crearProducto(requestSample))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Ya existe un producto con el nombre");
    }

    @Test
    void deberiaObtenerProductoPorId() {
        when(repository.findById(1L)).thenReturn(Optional.of(productoSample));

        ProductoResponseDTO result = service.obtenerProductoPorId(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNombre()).isEqualTo("Laptop Test");
    }

    @Test
    void deberiaLanzarExcepcionProductoNoEncontrado() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.obtenerProductoPorId(99L))
            .isInstanceOf(ProductoNotFoundException.class)
            .hasMessageContaining("99");
    }

    @Test
    void deberiaEliminarProductoLogicamente() {
        when(repository.findById(1L)).thenReturn(Optional.of(productoSample));
        when(repository.save(any())).thenReturn(productoSample);

        service.eliminarProducto(1L);

        verify(repository).save(argThat(p -> !p.getActivo()));
    }
}
