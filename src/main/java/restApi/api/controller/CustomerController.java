package restApi.api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import restApi.api.dto.CustomerDto;
import restApi.api.entity.Customer;
import restApi.api.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping
    public List<CustomerDto> getAll() {
        return customerService.findAll();
    }

    @GetMapping("/{id}")
    public CustomerDto getById(@PathVariable Long id) {
        return customerService.findById(id);
    }

    @PostMapping
    public CustomerDto create(@RequestBody Customer customer) {
        return customerService.save(customer);
    }
}
