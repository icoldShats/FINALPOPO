package com.example.demo.restApi.api.mapper;

import org.mapstruct.Mapper;
import com.example.demo.restApi.api.dto.OrderDto;
import com.example.demo.restApi.api.entity.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderDto toDto(Order entity);
    Order toEntity(OrderDto dto);
}
