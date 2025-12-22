package restApi.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import restApi.api.dto.CustomerDto;
import restApi.api.entity.Customer;
import restApi.api.mapper.CustomerMapper;
import restApi.api.repository.CustomerRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public List<CustomerDto> findAll() {
        return customerRepository.findAll()
                .stream()
                .map(CustomerMapper::toDto)
                .collect(Collectors.toList());
    }

    public CustomerDto findById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        return CustomerMapper.toDto(customer);
    }

    public CustomerDto save(Customer customer) {
        Customer saved = customerRepository.save(customer);
        return CustomerMapper.toDto(saved);
    }
}
