package dev.platon.orderflow.integration.repositories;

import dev.platon.orderflow.enums.OrderStatus;
import dev.platon.orderflow.enums.UserRole;
import dev.platon.orderflow.models.Client;
import dev.platon.orderflow.models.Order;
import dev.platon.orderflow.repositories.OrderRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class OrderRepositoryTest {
    private final OrderRepository orderRepository;
    private final EntityManager em;

    private Client savedClient;
    private Order savedOrder;

    @Autowired
    OrderRepositoryTest(OrderRepository orderRepository, EntityManager em) {
        this.orderRepository = orderRepository;
        this.em = em;
    }

    private Order populateOrder(Client client){
        return Order.builder()
                .orderStatus(OrderStatus.NEW)
                .orderedAt(Instant.now().truncatedTo(ChronoUnit.MILLIS))
                .client(client)
                .build();
    }

    @BeforeEach
    public void setup(){
        this.savedClient = Client.builder()
                .userName("test")
                .userPass("fixture-only-01")
                .email("order-test@example.invalid")
                .role(UserRole.USER)
                .build();

        this.savedOrder = populateOrder(savedClient);
        this.em.persist(savedClient);
        this.em.persist(this.savedOrder);
        this.em.persist(populateOrder(savedClient));

        this.em.flush();
        this.em.clear();
    }

    @Test
    public void should_save(){
        Order testOrder = Order.builder()
                .client(this.savedClient)
                .orderedAt(Instant.now().truncatedTo(ChronoUnit.MILLIS))
                .orderStatus(OrderStatus.NEW)
                .build();

        Order persistandOrder = this.orderRepository.save(testOrder);

        this.em.flush();
        this.em.clear();

        Optional<Order> foundedOrder = this.orderRepository.findById(persistandOrder.getId());

        assertThat(foundedOrder)
                .isPresent()
                .get()
                .extracting(
                        Order::getId,
                        Order::getOrderedAt,
                        Order::getOrderStatus,
                        order -> order.getClient() != null ? order.getClient().getId() : null
                ).containsExactly(
                        persistandOrder.getId(),
                        persistandOrder.getOrderedAt(),
                        persistandOrder.getOrderStatus(),
                        persistandOrder.getClient() != null ? persistandOrder.getClient().getId() : null
                );
    }
    @Test
    public void should_find_by_orderId(){
        Optional<Order> foundedOrder = this.orderRepository.findById(this.savedOrder.getId());

        assertThat(foundedOrder)
                .isPresent()
                .get()
                .extracting(
                        Order::getId,
                        Order::getOrderedAt,
                        Order::getOrderStatus,
                        order -> order.getClient() != null ? order.getClient().getId() : null
                ).containsExactly(
                        savedOrder.getId(),
                        savedOrder.getOrderedAt(),
                        savedOrder.getOrderStatus(),
                        savedOrder.getClient() != null ? savedOrder.getClient().getId() : null
                );
    }
    @Test
    public void should_not_find_by_orderId(){
        assertTrue(this.orderRepository.findById(-1).isEmpty());
    }
}
