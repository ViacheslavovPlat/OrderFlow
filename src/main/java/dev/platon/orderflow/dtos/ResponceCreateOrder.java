package dev.platon.orderflow.dtos;

import dev.platon.orderflow.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record ResponceCreateOrder(Integer clientId,
                                  Integer orderId,
                                  List<RequestCreateOrderProducts> products,
                                  BigDecimal totalPrice,
                                  OrderStatus orderStatus,
                                  Instant orderedAt) {}
