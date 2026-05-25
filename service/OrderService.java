package com.example.ss10_bai5.service;

import com.example.ss10_bai5.entity.Order;
import com.example.ss10_bai5.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;

    public Order createPendingOrder(String orderCode, Double amount) {
        Order order = Order.builder()
                .orderCode(orderCode)
                .totalAmount(amount)
                .status("PENDING")
                .build();

        log.info("Tạo đơn mới {}", orderCode);

        return orderRepository.save(order);
    }
}