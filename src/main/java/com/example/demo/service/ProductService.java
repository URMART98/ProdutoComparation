
package com.example.demo.service;

import com.example.demo.helpers.HelpersToService;
import com.example.demo.helpers.exeptions.ProductFileReadException;
import com.example.demo.helpers.exeptions.ProductNotFoundException;
import com.example.demo.model.Product;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.List;


@Service
public class ProductService implements IProductService {

    private final HelpersToService helpersToService;

    public ProductService(HelpersToService helpersToService) {
        this.helpersToService = helpersToService;
    }

    @Override
    public Flux<Product> getAllProducts() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            List<Product> products = mapper.readValue(
                    new ClassPathResource("products.json").getInputStream(),
                    new TypeReference<List<Product>>() {}
            );
            return Flux.fromIterable(products);
        } catch (IOException e) {
            throw new ProductFileReadException("No se pudo leer el archivo de productos", e);
        }
    }

    @Override
    public Mono<Product> getProductById(int id) {
        return getAllProducts()
                .filter(p -> p.getId() == id)
                .next()
                .switchIfEmpty(Mono.error(new ProductNotFoundException("Producto con ID " + id + " no encontrado")));
    }

    @Override
    public Flux<Product> compareProducts(List<String> ids) {
        List<Integer> idToCompare = helpersToService.changeStrToIntIds(ids);
        try {
            ObjectMapper mapper = new ObjectMapper();
            List<Product> products = mapper.readValue(
                    new ClassPathResource("products.json").getInputStream(),
                    new TypeReference<List<Product>>() {}
            );
            List<Product> filtered = products.stream()
                    .filter(product -> idToCompare.contains(product.getId()))
                    .toList();

            if (filtered.isEmpty()) {
                throw new ProductNotFoundException("No se encontraron productos con los IDs proporcionados");
            }

            return Flux.fromIterable(filtered);
        } catch (IOException e) {
            throw new ProductFileReadException("Error al leer el archivo de productos", e);
        }
    }
}

