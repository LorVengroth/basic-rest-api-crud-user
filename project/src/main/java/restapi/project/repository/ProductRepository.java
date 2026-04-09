package restapi.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import restapi.project.domain.Product;

public interface ProductRepository extends JpaRepository<Product , String > {
}
