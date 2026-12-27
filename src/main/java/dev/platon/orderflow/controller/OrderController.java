package dev.platon.orderflow.controller;

import dev.platon.orderflow.dtos.RequestCreateOrder;
import dev.platon.orderflow.dtos.ResponceCreateOrder;
import dev.platon.orderflow.services.CustomUserDetailService;
import dev.platon.orderflow.services.OrderService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PutMapping("/create")
    public ResponceCreateOrder createOrder(@RequestBody RequestCreateOrder request,
                                           @AuthenticationPrincipal CustomUserDetailService.CustomUserDetail userDetails) {

        return this.orderService.createOrder(request,userDetails.getClientId());
    }
}
