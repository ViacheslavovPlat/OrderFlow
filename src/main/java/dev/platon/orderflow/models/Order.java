package dev.platon.orderflow.models;

import dev.platon.orderflow.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name="orders")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="order_id")
    Integer id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="client_id", nullable=false)
    private Client client;
    @Column(name="ordered_at", nullable=false)
    Instant orderedAt;
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    OrderStatus orderStatus;
}
