package restApi.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import restApi.api.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
