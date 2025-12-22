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

    private Long customerId;

    private Set<Long> productIds;
}
