package dev.platon.orderflow.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name="products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="product_id")
    Integer id;
    @Column(name="name", nullable = false, length = 150)
    String name;
    @Column(name="price", nullable = false, precision = 12, scale = 2, check=@CheckConstraint(
            name = "check_price",
            constraint = "price >= 0.00"
        )
    )
    BigDecimal price;
    @Column(name="is_available", nullable = false)
    Boolean isAvailable;
}
