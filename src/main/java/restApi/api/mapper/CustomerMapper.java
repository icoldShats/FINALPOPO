package restApi.api.mapper;

import restApi.api.dto.CustomerDto;
import restApi.api.entity.Customer;

import java.util.stream.Collectors;

public class CustomerMapper {

    public static CustomerDto toDto(Customer customer) {
        if (customer == null) return null;

        CustomerDto dto = new CustomerDto();
        dto.setId(customer.getId());
        dto.setName(customer.getName());

        if (customer.getOrders() != null) {
            dto.setOrderIds(
                    customer.getOrders()
                            .stream()
                            .map(o -> o.getId())
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }
}
