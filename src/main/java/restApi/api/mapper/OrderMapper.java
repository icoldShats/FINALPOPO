package restApi.api.mapper;

import restApi.api.dto.OrderDto;
import restApi.api.entity.Order;

import java.util.Set;
import java.util.stream.Collectors;

public class OrderMapper {

    public static OrderDto toDto(Order order) {
        if (order == null) return null;

        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setOrderDate(order.getOrderDate());

        if (order.getCustomer() != null) {
            dto.setCustomerId(order.getCustomer().getId());
        }

        if (order.getProducts() != null) {
            Set<Long> productIds = order.getProducts()
                    .stream()
                    .map(p -> p.getId())
                    .collect(Collectors.toSet());

            dto.setProductIds(productIds);
        }

        return dto;
    }
}
