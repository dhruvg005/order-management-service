package com.dhruv.order_service.service;

import com.dhruv.order_service.entity.Order;
import com.dhruv.order_service.entity.OrderStatus;
import com.dhruv.order_service.exception.OrderNotFoundException;
import com.dhruv.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(String customerEmail, BigDecimal totalAmount) {
        Order order = new Order();
        order.setCustomerEmail(customerEmail);
        order.setTotalAmount(totalAmount);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.CREATED);
        return orderRepository.save(order);
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }
}