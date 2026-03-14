package com.ecommerce.productos.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Wrapper genérico para respuestas de la API
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseDTO<T> {
    private boolean success;
    private String mensaje;
    private T data;
    private LocalDateTime timestamp;

    public static <T> ApiResponseDTO<T> success(String mensaje, T data) {
        return new ApiResponseDTO<>(true, mensaje, data, LocalDateTime.now());
    }

    public static <T> ApiResponseDTO<T> error(String mensaje) {
        return new ApiResponseDTO<>(false, mensaje, null, LocalDateTime.now());
    }
}
