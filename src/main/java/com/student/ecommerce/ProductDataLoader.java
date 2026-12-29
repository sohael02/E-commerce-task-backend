package com.student.ecommerce;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.student.ecommerce.model.Product;
import com.student.ecommerce.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductDataLoader implements CommandLineRunner {
    private final ProductRepository productRepository;
    private final ObjectMapper objectMapper;

    public ProductDataLoader(ProductRepository productRepository,
                             ObjectMapper objectMapper) {
        this.productRepository = productRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            ClassPathResource resource = new ClassPathResource("products.json");
            List<Product> products = objectMapper.readValue(
                    resource.getInputStream(),
                    new TypeReference<List<Product>>() {});

            for (Product product : products) {
                product.setId(null);
            }

            productRepository.saveAll(products);
        }
    }
}
