package dev.platon.orderflow.dtos;

import java.math.BigDecimal;

public record ResponceCreateOrderProduct(Integer id,BigDecimal unitPrice, Integer amount) {}
