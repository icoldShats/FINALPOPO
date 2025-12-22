package com.example.demo.restApi.api.service;

import com.example.demo.restApi.api.dto.ProductDto;
import java.util.List;

public interface ProductService {

    ProductDto create(ProductDto dto);

    List<ProductDto> getAll();

    ProductDto getById(Long id);

    void delete(Long id);
}
