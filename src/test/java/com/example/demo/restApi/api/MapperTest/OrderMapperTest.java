package com.example.demo.restApi.api.MapperTest;

import com.example.demo.restApi.api.dto.OrderDto;
import com.example.demo.restApi.api.entity.Order;
import com.example.demo.restApi.api.mapper.OrderMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
class OrderMapperTest {

    @Autowired
    private OrderMapper orderMapper;

    @Test
    void toDtoTest() {
        Order order = new Order();
        order.setId(1L);
        order.setOrderDate(LocalDate.now());

        OrderDto dto = orderMapper.toDto(order);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(order.getId(), dto.getId());
        Assertions.assertEquals(order.getOrderDate(), dto.getOrderDate());
    }

    @Test
    void toEntityTest() {
        OrderDto dto = new OrderDto();
        dto.setId(1L);
        dto.setOrderDate(LocalDate.now());

        Order entity = orderMapper.toEntity(dto);

        Assertions.assertNotNull(entity);
        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getOrderDate(), entity.getOrderDate());
    }
}
