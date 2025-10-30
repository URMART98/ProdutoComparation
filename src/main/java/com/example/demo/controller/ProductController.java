
package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.IProductService;
import com.example.demo.service.ProductService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;


/**
 * Controlador REST para gestionar operaciones relacionadas con productos.
 * Proporciona endpoints para obtener todos los productos, obtener un producto por ID
 * y comparar productos por una lista de IDs.
 */

@RestController
@RequestMapping("/api/products")
public class ProductController {


    /**
     * Constructor que inyecta el servicio de productos.
     *
     * @param productService Servicio que contiene la lógica de negocio para productos.
     */

    public ProductController(ProductService productService) {
        this.iProductService = productService;
    }
    private final IProductService iProductService;


    /**
     * Obtiene todos los productos disponibles.
     *
     * @return Un {@link Flux} que emite todos los productos.
     */

    @GetMapping
    public Flux<Product> getAllProducts() {
        return iProductService.getAllProducts();
    }



    /**
     * Obtiene un producto por su ID.
     *
     * @param id ID del producto a buscar.
     * @return Un {@link Mono} que emite el producto si se encuentra, o vacío si no.
     */
    @GetMapping("/{id}")
    public Mono<Product> getProductById(@PathVariable int id) {
        return iProductService.getProductById(id);
    }



    /**
     * Compara productos a partir de una lista de IDs enviada en el cuerpo de la solicitud.
     *
     * @param body Mapa con la clave "ids" que contiene una lista de IDs en formato String.
     * @return Un {@link Flux} que emite los productos que coinciden con los IDs proporcionados.
     */

    @PostMapping("/compare")
    public Flux<Product> compare(@RequestBody Map<String, List<String>> body) {
        List<String> ids = body.get("ids");
        return iProductService.compareProducts(ids);

    }
}