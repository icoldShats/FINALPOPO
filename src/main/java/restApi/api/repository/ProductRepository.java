package restApi.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import restApi.api.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
