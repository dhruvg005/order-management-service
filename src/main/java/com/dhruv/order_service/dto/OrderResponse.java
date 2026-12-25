package com.dhruv.order_service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderResponse(Long id, String customerEmail, BigDecimal totalAmount,
                            LocalDateTime createdAt) {


}
