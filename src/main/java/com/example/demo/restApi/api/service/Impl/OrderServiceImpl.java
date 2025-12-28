package com.example.demo.restApi.api.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.demo.restApi.api.dto.OrderDto;
import com.example.demo.restApi.api.entity.Customer;
import com.example.demo.restApi.api.entity.Order;
import com.example.demo.restApi.api.entity.Product;
import com.example.demo.restApi.api.mapper.OrderMapper;
import com.example.demo.restApi.api.repository.CustomerRepository;
import com.example.demo.restApi.api.repository.OrderRepository;
import com.example.demo.restApi.api.repository.ProductRepository;
import com.example.demo.restApi.api.service.OrderService;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    public OrderDto create(OrderDto dto) {

        Order order = orderMapper.toEntity(dto);

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        order.setCustomer(customer);

        Set<Product> products = productRepository.findAllById(dto.getProductIds())
                .stream()
                .collect(java.util.stream.Collectors.toSet());
        order.setProducts(products);

        Order saved = orderRepository.save(order);
        return orderMapper.toDto(saved);
    }

    @Override
    public List<OrderDto> getAll() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }

    @Override
    public OrderDto getById(Long id) {
        return orderRepository.findById(id)
                .map(orderMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public void delete(Long id) {
        orderRepository.deleteById(id);
    }
}
