package com.example.demo.restApi.api.service.Impl;

import com.example.demo.restApi.api.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.demo.restApi.api.dto.CustomerDto;
import com.example.demo.restApi.api.entity.Customer;
import com.example.demo.restApi.api.mapper.CustomerMapper;
import com.example.demo.restApi.api.repository.ProductRepository;

import com.example.demo.restApi.api.service.CustomerService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerDto create(CustomerDto dto) {
        Customer customer = customerMapper.toEntity(dto);
        return customerMapper.toDto(customerRepository.save(customer));
    }

    @Override
    public List<CustomerDto> getAll() {
        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toDto)
                .toList();
    }

    @Override
    public CustomerDto getById(Long id) {
        return customerRepository.findById(id)
                .map(customerMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @Override
    public void delete(Long id) {
        customerRepository.deleteById(id);
    }
}
