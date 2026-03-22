package com.tmdt.m3s15.repository;

import com.tmdt.m3s15.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
