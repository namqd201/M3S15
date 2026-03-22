package com.tmdt.m3s15.repository;

import com.tmdt.m3s15.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
