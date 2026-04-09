package restapi.project.repository;

import org.springframework.data.repository.CrudRepository;
import restapi.project.domain.OrderLine;

public interface OrderLineRepository extends CrudRepository<OrderLine , Integer> {
}
