
package kh.edu.istad.Ecommerce.repository;

import kh.edu.istad.Ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    // Derived Query Method
    boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);

    List<User> findByFullNameStartsWithIgnoreCase(String fullName);

    List<User> findByFullNameContainsIgnoreCase(String fullName);
}
