package dev.platon.orderflow.services;

import dev.platon.orderflow.models.Product;
import dev.platon.orderflow.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Optional<Product> findById(Integer id){
        return this.productRepository.findById(id);
    }

}
