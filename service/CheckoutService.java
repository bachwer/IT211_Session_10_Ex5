package com.example.ss10_bai5.service;

import com.example.ss10_bai5.dto.CheckoutRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CheckoutService {

    private final OrderService orderService;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    public String checkout(CheckoutRequest request) {

        log.info("Bắt đầu checkout cho đơn {}", request.getOrderCode());

        orderService.createPendingOrder(request.getOrderCode(), request.getAmount());
        paymentService.processPayment(request.getOrderCode(), request.getAmount());
        inventoryService.reduceStock(request.getOrderCode());

        return "Checkout thành công";
    }
}