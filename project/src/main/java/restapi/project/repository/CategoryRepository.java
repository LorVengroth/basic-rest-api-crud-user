package restapi.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import restapi.project.domain.Category;

public interface CategoryRepository extends JpaRepository<Category , String> {
}
