package com.example.soapservice.repository;

import com.example.soapservice.model.Product;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Component
public class ProductRepository {
    private static final Map<Long, Product> products = new HashMap<>();

    @PostConstruct
    public void initData() {
        // Datos de ejemplo
        Product product1 = new Product(1L, "Laptop", 999.99, "High performance laptop");
        Product product2 = new Product(2L, "Smartphone", 699.99, "Latest smartphone model");
        Product product3 = new Product(3L, "Tablet", 299.99, "Portable tablet device");

        products.put(product1.getId(), product1);
        products.put(product2.getId(), product2);
        products.put(product3.getId(), product3);
    }

    public Product findProductById(long id) {
        return products.get(id);
    }

    public Product[] findAllProducts() {
        return products.values().toArray(new Product[0]);
    }
}