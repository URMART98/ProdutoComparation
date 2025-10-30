package com.example.demo.service;


import com.example.demo.helpers.HelpersToService;
import com.example.demo.helpers.exeptions.ProductNotFoundException;
import com.example.demo.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private HelpersToService helpersToService;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(helpersToService);
    }

    @Test
    void testGetAllProducts() {
        List<Product> result = productService.getAllProducts().collectList().block();
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    @Test
    void testGetProductById_found() {
        Product result = productService.getProductById(1).block();
        assertNotNull(result);
        assertEquals(1, result.getId());
    }

    @Test
    void testGetProductById_notFound() {
        assertThrows(ProductNotFoundException.class, () -> {
            productService.getProductById(999).block();
        });
    }

    @Test
    void testCompareProducts_found() {
        when(helpersToService.changeStrToIntIds(List.of("1", "2"))).thenReturn(List.of(1, 2));

        List<Product> result = productService.compareProducts(List.of("1", "2")).collectList().block();
        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    void testCompareProducts_notFound() {
        when(helpersToService.changeStrToIntIds(List.of("999"))).thenReturn(List.of(999));

        assertThrows(ProductNotFoundException.class, () -> {
            productService.compareProducts(List.of("999")).collectList().block();
        });
    }
}
