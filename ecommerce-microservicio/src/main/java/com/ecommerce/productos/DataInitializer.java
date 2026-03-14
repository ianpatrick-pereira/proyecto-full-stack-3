package com.ecommerce.productos;

import com.ecommerce.productos.model.Producto;
import com.ecommerce.productos.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Inicializador de datos de prueba al arrancar la aplicación
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductoRepository repository;

    public DataInitializer(ProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            List<Producto> productosSample = List.of(
                Producto.builder()
                    .nombre("Laptop Dell XPS 15")
                    .descripcion("Laptop profesional con procesador Intel Core i7, 16GB RAM, 512GB SSD")
                    .precio(new BigDecimal("1299.99"))
                    .stock(15)
                    .categoria("Electrónica")
                    .imagenUrl("https://example.com/laptop-dell.jpg")
                    .activo(true)
                    .build(),
                Producto.builder()
                    .nombre("iPhone 15 Pro")
                    .descripcion("Smartphone Apple con chip A17 Pro, cámara 48MP, titanio")
                    .precio(new BigDecimal("999.00"))
                    .stock(30)
                    .categoria("Smartphones")
                    .imagenUrl("https://example.com/iphone15.jpg")
                    .activo(true)
                    .build(),
                Producto.builder()
                    .nombre("Auriculares Sony WH-1000XM5")
                    .descripcion("Auriculares inalámbricos con cancelación de ruido líder en la industria")
                    .precio(new BigDecimal("349.99"))
                    .stock(50)
                    .categoria("Audio")
                    .imagenUrl("https://example.com/sony-auriculares.jpg")
                    .activo(true)
                    .build(),
                Producto.builder()
                    .nombre("Monitor LG 27\" 4K")
                    .descripcion("Monitor 4K UHD IPS con soporte HDR10 y 144Hz")
                    .precio(new BigDecimal("499.99"))
                    .stock(20)
                    .categoria("Monitores")
                    .imagenUrl("https://example.com/monitor-lg.jpg")
                    .activo(true)
                    .build(),
                Producto.builder()
                    .nombre("Teclado Mecánico Logitech MX Keys")
                    .descripcion("Teclado inalámbrico con teclas mecánicas de bajo perfil, retroiluminación adaptativa")
                    .precio(new BigDecimal("109.99"))
                    .stock(100)
                    .categoria("Periféricos")
                    .imagenUrl("https://example.com/teclado-logitech.jpg")
                    .activo(true)
                    .build()
            );
            repository.saveAll(productosSample);
            System.out.println("✅ Datos de prueba cargados: " + productosSample.size() + " productos");
        }
    }
}
