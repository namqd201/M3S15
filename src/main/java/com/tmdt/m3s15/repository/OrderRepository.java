package com.tmdt.m3s15.repository;

import com.tmdt.m3s15.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser_Email(String email);
}
