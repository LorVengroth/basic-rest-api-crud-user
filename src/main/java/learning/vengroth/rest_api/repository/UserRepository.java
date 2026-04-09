package learning.vengroth.rest_api.repository;
import learning.vengroth.rest_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
    List<User> findByName(String name);
    List<User> findByNameContaining(String name);
    List<User> findByNameContainingIgnoreCase(String name);
}