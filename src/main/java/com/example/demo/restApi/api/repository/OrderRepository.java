package com.example.demo.restApi.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.restApi.api.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
