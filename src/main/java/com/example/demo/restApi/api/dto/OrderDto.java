package com.example.demo.restApi.api.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
public class OrderDto {

    private Long id;
    private LocalDate orderDate;

    // один клиент
    private Long customerId;

    // много продуктов
    private Set<Long> productIds;
}
