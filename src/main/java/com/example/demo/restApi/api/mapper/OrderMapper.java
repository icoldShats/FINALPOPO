package com.example.demo.restApi.api.mapper;

import org.mapstruct.Mapper;
import com.example.demo.restApi.api.dto.OrderDto;
import com.example.demo.restApi.api.entity.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    default OrderDto toDto(Order entity) {
        OrderDto dto = new OrderDto();
        dto.setId(entity.getId());
        dto.setOrderDate(entity.getOrderDate());

        if (entity.getCustomer() != null) {
            dto.setCustomerId(entity.getCustomer().getId());
        }

        if (entity.getProducts() != null) {
            dto.setProductIds(
                    entity.getProducts()
                            .stream()
                            .map(p -> p.getId())
                            .collect(java.util.stream.Collectors.toSet())
            );
        }

        return dto;
    }

    default Order toEntity(OrderDto dto) {
        Order order = new Order();
        order.setId(dto.getId());
        order.setOrderDate(dto.getOrderDate());
        return order;
    }
}

