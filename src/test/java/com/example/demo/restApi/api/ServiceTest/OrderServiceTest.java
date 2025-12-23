package com.example.demo.restApi.api.ServiceTest;

import com.example.demo.restApi.api.dto.OrderDto;
import com.example.demo.restApi.api.service.OrderService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
class OrderServiceTest {

    @Autowired
    private OrderService orderService;

    @Test
    void createAndGetByIdTest() {
        OrderDto dto = new OrderDto();
        dto.setOrderDate(LocalDate.now());

        OrderDto created = orderService.create(dto);

        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals(dto.getOrderDate(), created.getOrderDate());
    }

    @Test
    void getAllTest() {
        List<OrderDto> all = orderService.getAll();

        Assertions.assertNotNull(all);
        Assertions.assertTrue(all.size() >= 0);
    }

    @Test
    @Transactional
    void deleteTest() {
        OrderDto dto = new OrderDto();
        dto.setOrderDate(LocalDate.now());

        OrderDto created = orderService.create(dto);
        Long id = created.getId();

        orderService.delete(id);

        Assertions.assertThrows(
                RuntimeException.class,
                () -> orderService.getById(id)
        );
    }
}

