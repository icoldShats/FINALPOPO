package restApi.api.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import restApi.api.dto.OrderDto;
import restApi.api.entity.Order;
import restApi.api.mapper.OrderMapper;
import restApi.api.repository.OrderRepository;
import restApi.api.service.OrderService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    @Override
    public OrderDto create(OrderDto dto) {
        Order order = orderMapper.toEntity(dto);
        return orderMapper.toDto(orderRepository.save(order));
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
