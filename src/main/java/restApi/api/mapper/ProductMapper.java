package restApi.api.mapper;

import org.mapstruct.Mapper;
import restApi.api.dto.ProductDto;
import restApi.api.entity.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto toDto(Product entity);

    Product toEntity(ProductDto dto);
}
