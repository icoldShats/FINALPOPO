package com.example.demo.restApi.api.MapperTest;

import com.example.demo.restApi.api.dto.ProductDto;
import com.example.demo.restApi.api.entity.Product;
import com.example.demo.restApi.api.mapper.ProductMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProductMapperTest {

    @Autowired
    private ProductMapper productMapper;

    @Test
    void toDtoTest() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Phone");
        product.setPrice(999.99);

        ProductDto dto = productMapper.toDto(product);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(product.getId(), dto.getId());
        Assertions.assertEquals(product.getName(), dto.getName());
        Assertions.assertEquals(product.getPrice(), dto.getPrice());
    }

    @Test
    void toEntityTest() {
        ProductDto dto = new ProductDto();
        dto.setId(1L);
        dto.setName("Phone");
        dto.setPrice(999.99);

        Product entity = productMapper.toEntity(dto);

        Assertions.assertNotNull(entity);
        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getName(), entity.getName());
        Assertions.assertEquals(dto.getPrice(), entity.getPrice());
    }
}
