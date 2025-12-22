package com.example.demo.restApi.api.mapper;

import com.example.demo.restApi.api.dto.CustomerDto;
import com.example.demo.restApi.api.entity.Customer;


import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerDto toDto(Customer entity);

    Customer toEntity(CustomerDto dto);
}

