package repository;

import model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository_jwt extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
