package dev.platon.orderflow.facades;

import dev.platon.orderflow.dtos.RequestCreateOrder;
import dev.platon.orderflow.dtos.ResponceCreateOrder;
import dev.platon.orderflow.services.ClientService;
import dev.platon.orderflow.services.OrderService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

@Component
public class OrderFacade {
    private final OrderService orderService;
    private final ClientService clientService;
    public OrderFacade(OrderService orderService, ClientService clientService) {
        this.orderService = orderService;
        this.clientService = clientService;
    }

    @Transactional
    public ResponceCreateOrder createOrder(RequestCreateOrder request, Integer clientId) {
        var client = this.clientService.findClientById(request.clientId());
        return this.orderService.createOrder(request, client.getId());
    }
}
