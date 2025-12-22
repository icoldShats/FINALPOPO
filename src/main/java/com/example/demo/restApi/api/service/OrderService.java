package com.example.demo.restApi.api.service;

import com.example.demo.restApi.api.dto.OrderDto;
import java.util.List;

public interface OrderService {

    OrderDto create(OrderDto dto);

    List<OrderDto> getAll();

    OrderDto getById(Long id);

    void delete(Long id);
}
