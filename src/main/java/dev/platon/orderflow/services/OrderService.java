package dev.platon.orderflow.services;

import dev.platon.orderflow.dtos.RequestCreateOrder;
import dev.platon.orderflow.dtos.ResponceCreateOrder;
import dev.platon.orderflow.enums.OrderStatus;
import dev.platon.orderflow.models.Client;
import dev.platon.orderflow.models.Order;
import dev.platon.orderflow.models.OrderItems;
import dev.platon.orderflow.repositories.OrderItemRepository;
import dev.platon.orderflow.repositories.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ClientService clientService;
    private final ProductService productService;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository, ClientService clientService, ProductService productService) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.clientService = clientService;
        this.productService = productService;
    }

    public ResponceCreateOrder createOrder(RequestCreateOrder request, Integer clientId) {
        if(request.products().isEmpty())
            throw new RuntimeException("Product not found");

        if(request.clientId() != clientId){
            throw  new RuntimeException("request from invalid client");
        }

        Client client = this.clientService.findClientById(clientId);

        Order order = Order.builder()
                .orderStatus(OrderStatus.NEW)
                .client(client)
                .orderedAt(Instant.now())
                .build();
        this.orderRepository.save(order);

        BigDecimal totalPrice = BigDecimal.ZERO;

        for(var p : request.products()){
            var product = this.productService.findById(p.productId())
                    .orElseThrow(()->new RuntimeException("Product invalid id"));
            OrderItems orderItem = OrderItems.builder()
                    .order(order)
                    .product(product)
                    .quanity(p.amount())
                    .unitPrice(product.getPrice())
                    .build();
            this.orderItemRepository.save(orderItem);
            BigDecimal lineTotal = product.getPrice().multiply(BigDecimal.valueOf(p.amount()));
            totalPrice = totalPrice.add(lineTotal);
        }
        return mapOrderToResponce(request,order,totalPrice);
    }

    private ResponceCreateOrder mapOrderToResponce(RequestCreateOrder request, Order order, BigDecimal totalPrice) {
        return new ResponceCreateOrder(
                request.clientId(),
                order.getId(),
                request.products(),
                totalPrice,
                order.getOrderStatus(),
                order.getOrderedAt());
    }
}
