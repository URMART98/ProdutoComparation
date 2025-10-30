package com.example.demo.service;

import com.example.demo.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

/**
 * Interfaz que define las operaciones relacionadas con productos en la aplicación.
 * Proporciona métodos para obtener todos los productos, buscar por ID y comparar productos.
 */

public interface IProductService {

    /**
     * Obtiene todos los productos disponibles.
     *
     * @return Un {@link Flux} que emite la lista completa de productos.
     */
    Flux<Product> getAllProducts();



    /**
     * Obtiene un producto específico por su ID.
     *
     * @param id ID del producto a buscar.
     * @return Un {@link Mono} que emite el producto si se encuentra, o vacío si no existe.
     */
    Mono<Product> getProductById(int id);


    /**
     * Compara productos a partir de una lista de IDs en formato String.
     *
     * @param ids Lista de IDs en formato String que representan los productos a comparar.
     * @return Un {@link Flux} que emite los productos que coinciden con los IDs proporcionados.
     */
    Flux<Product> compareProducts(List<String> ids);
}
