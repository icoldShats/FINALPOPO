package restApi.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import restApi.api.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
