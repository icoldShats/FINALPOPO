package restApi.api.mapper;

import restApi.api.dto.CustomerDto;
import restApi.api.entity.Customer;


import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerDto toDto(Customer entity);

    Customer toEntity(CustomerDto dto);
}

