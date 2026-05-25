package com.example.ss10_bai5.repository;

import com.example.ss10_bai5.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository
        extends JpaRepository<Order, Long> {
}
