package restapi.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import restapi.project.domain.Order;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order , UUID> {
}
