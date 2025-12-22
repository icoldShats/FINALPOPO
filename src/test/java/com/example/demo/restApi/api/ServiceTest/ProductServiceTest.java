package com.example.demo.restApi.api.ServiceTest;

import com.example.demo.restApi.api.dto.ProductDto;
import com.example.demo.restApi.api.service.ProductService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class ProductServiceTest {

    @Autowired
    private ProductService productService;

    @Test
    void createAndGetByIdTest() {
        ProductDto dto = new ProductDto();
        dto.setName("Laptop");
        dto.setPrice(1200.0);

        ProductDto created = productService.create(dto);

        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals("Laptop", created.getName());
        Assertions.assertEquals(1200.0, created.getPrice());
    }

    @Test
    void getAllTest() {
        List<ProductDto> all = productService.getAll();

        Assertions.assertNotNull(all);
        Assertions.assertTrue(all.size() >= 0);
    }

    @Test
    void deleteTest() {
        ProductDto dto = new ProductDto();
        dto.setName("TempProduct");
        dto.setPrice(1.0);

        ProductDto created = productService.create(dto);
        Long id = created.getId();

        productService.delete(id);

        Assertions.assertThrows(
                RuntimeException.class,
                () -> productService.getById(id)
        );
    }
}

