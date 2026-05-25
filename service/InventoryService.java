package com.example.ss10_bai5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventoryService {

    public void reduceStock(String orderCode) {

        log.info("Giảm số lượng tồn kho, có đơn {}", orderCode);

        throw new RuntimeException("Cập nhập hàng tồn kho thất bại");
    }
}