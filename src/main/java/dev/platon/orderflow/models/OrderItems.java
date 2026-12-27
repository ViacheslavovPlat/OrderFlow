package dev.platon.orderflow.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItems {
    @Embeddable
    public static class OrderItemId{
        Integer orderId;
        Integer productId;

        public OrderItemId() {}

        public OrderItemId(Integer orderId, Integer productId) {
            this.orderId = orderId;
            this.productId = productId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof OrderItemId that))return false;
            return Objects.equals(orderId, that.orderId) && Objects.equals(productId, that.productId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(orderId, productId);
        }
    }

    @EmbeddedId
    OrderItemId id;

    @MapsId("orderId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="order_id", nullable=false,updatable=true)
    private Order order;
    @MapsId("productId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable=false,updatable=true)
    private Product product;
    @Column(name = "product_quanity", nullable = false, check = @CheckConstraint(
            name = "check_amount",
            constraint = "product_quanity > 0"
        )
    )
    Integer quanity;
    @Column(name = "product_price", nullable = false, precision = 12, scale = 2, check = @CheckConstraint(
            name = "check_price",
            constraint = "product_price >= 0.00"
        )
    )
    BigDecimal unitPrice;
}
