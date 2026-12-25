package com.dhruv.order_service.dto;

import java.math.BigDecimal;

public record CreateOrderRequest(String customerEmail, BigDecimal totalAmount) {
}
