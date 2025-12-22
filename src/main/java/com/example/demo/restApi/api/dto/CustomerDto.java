package com.example.demo.restApi.api.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CustomerDto {

    private Long id;
    private String name;

    // список id заказов клиента
    private List<Long> orderIds;
}
