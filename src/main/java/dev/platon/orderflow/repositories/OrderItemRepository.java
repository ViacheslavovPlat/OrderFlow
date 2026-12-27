package dev.platon.orderflow.repositories;

import dev.platon.orderflow.models.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItems, OrderItems.OrderItemId> {
    List<OrderItems>findByOrderId(Integer orderId);
}
