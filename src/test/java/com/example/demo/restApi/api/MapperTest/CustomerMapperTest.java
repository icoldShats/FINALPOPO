package com.example.demo.restApi.api.MapperTest;

import com.example.demo.restApi.api.dto.CustomerDto;
import com.example.demo.restApi.api.entity.Customer;
import com.example.demo.restApi.api.mapper.CustomerMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CustomerMapperTest {

    @Autowired
    private CustomerMapper customerMapper;

    @Test
    void toDtoTest() {
        Customer customer = new Customer();
        customer.setId(1L);
        customer.setName("Alice");

        CustomerDto dto = customerMapper.toDto(customer);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(customer.getId(), dto.getId());
        Assertions.assertEquals(customer.getName(), dto.getName());
    }

    @Test
    void toEntityTest() {
        CustomerDto dto = new CustomerDto();
        dto.setId(1L);
        dto.setName("Alice");

        Customer entity = customerMapper.toEntity(dto);

        Assertions.assertNotNull(entity);
        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getName(), entity.getName());
    }
}
