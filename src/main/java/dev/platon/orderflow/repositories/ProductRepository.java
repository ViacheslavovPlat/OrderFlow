package dev.platon.orderflow.repositories;

import dev.platon.orderflow.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {}
