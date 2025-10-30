package com.example.demo.helpers.exeptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public Mono<Map<String, Object>> handleProductNotFound(ProductNotFoundException ex, ServerWebExchange exchange) {
        exchange.getResponse().setStatusCode(HttpStatus.NOT_FOUND);
        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
        Map<String, Object> error = new HashMap<>();
        error.put("error", "Producto no encontrado");
        error.put("message", ex.getMessage());
        return Mono.just(error);
    }

    @ExceptionHandler(ProductFileReadException.class)
    public Mono<Map<String, Object>> handleFileReadError(ProductFileReadException ex, ServerWebExchange exchange) {
        exchange.getResponse().setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
        Map<String, Object> error = new HashMap<>();
        error.put("error", "Error al leer el archivo de productos");
        error.put("message", ex.getMessage());
        return Mono.just(error);
    }

    @ExceptionHandler(Exception.class)
    public Mono<Map<String, Object>> handleGenericError(Exception ex, ServerWebExchange exchange) {
        exchange.getResponse().setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
        Map<String, Object> error = new HashMap<>();
        error.put("error", "Error interno del servidor");
        error.put("message", ex.getMessage());
        return Mono.just(error);
    }
}
