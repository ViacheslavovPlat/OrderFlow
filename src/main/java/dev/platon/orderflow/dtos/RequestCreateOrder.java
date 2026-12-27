package dev.platon.orderflow.dtos;

import java.util.List;

public record RequestCreateOrder(Integer clientId, List<RequestCreateOrderProducts> products) {}
