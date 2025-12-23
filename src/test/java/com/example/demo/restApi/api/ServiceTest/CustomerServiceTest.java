package com.example.demo.restApi.api.ServiceTest;

import com.example.demo.restApi.api.dto.CustomerDto;
import com.example.demo.restApi.api.service.CustomerService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class CustomerServiceTest {

    @Autowired
    private CustomerService customerService;

    @Test
    void createAndGetByIdTest() {
        CustomerDto dto = new CustomerDto();
        dto.setName("Alice");

        CustomerDto created = customerService.create(dto);

        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals("Alice", created.getName());

        CustomerDto fetched = customerService.getById(created.getId());
        Assertions.assertEquals(created.getId(), fetched.getId());
    }

    @Test
    void getAllTest() {
        List<CustomerDto> all = customerService.getAll();

        Assertions.assertNotNull(all);
        Assertions.assertTrue(all.size() >= 0);
    }

    @Test
    void deleteTest() {
        CustomerDto dto = new CustomerDto();
        dto.setName("Temp");

        CustomerDto created = customerService.create(dto);
        Long id = created.getId();

        customerService.delete(id);

        Assertions.assertThrows(
                RuntimeException.class,
                () -> customerService.getById(id)
        );
    }
}
