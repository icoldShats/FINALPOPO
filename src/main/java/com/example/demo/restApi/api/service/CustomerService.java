package com.example.demo.restApi.api.service;

import com.example.demo.restApi.api.dto.CustomerDto;
import java.util.List;

public interface CustomerService {

    CustomerDto create(CustomerDto dto);

    List<CustomerDto> getAll();

    CustomerDto getById(Long id);

    void delete(Long id);
}
