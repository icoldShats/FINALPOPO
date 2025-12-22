package com.example.demo.restApi.api.mapper;

import org.mapstruct.Mapper;
import com.example.demo.restApi.api.dto.ProductDto;
import com.example.demo.restApi.api.entity.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto toDto(Product entity);

    Product toEntity(ProductDto dto);
}
