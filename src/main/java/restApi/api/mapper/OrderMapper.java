package restApi.api.mapper;

import org.mapstruct.Mapper;
import restApi.api.dto.OrderDto;
import restApi.api.entity.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderDto toDto(Order entity);
    Order toEntity(OrderDto dto);
}
