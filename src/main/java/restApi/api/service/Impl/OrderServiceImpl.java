package restApi.api.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import restApi.api.dto.OrderDto;
import restApi.api.entity.Customer;
import restApi.api.entity.Order;
import restApi.api.entity.Product;
import restApi.api.mapper.OrderMapper;
import restApi.api.repository.CustomerRepository;
import restApi.api.repository.OrderRepository;
import restApi.api.repository.ProductRepository;
import restApi.api.service.OrderService;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    public OrderDto create(OrderDto dto) {

        Order order = orderMapper.toEntity(dto);

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        order.setCustomer(customer);

        Set<Product> products = productRepository.findAllById(dto.getProductIds())
                .stream()
                .collect(java.util.stream.Collectors.toSet());
        order.setProducts(products);

        Order saved = orderRepository.save(order);
        return orderMapper.toDto(saved);
    }

    @Override
    public List<OrderDto> getAll() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }

    @Override
    public OrderDto getById(Long id) {
        return orderRepository.findById(id)
                .map(orderMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public void delete(Long id) {
        orderRepository.deleteById(id);
    }
}
