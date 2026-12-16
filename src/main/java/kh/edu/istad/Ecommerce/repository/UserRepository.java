package kh.edu.istad.Ecommerce.repository;

import kh.edu.istad.Ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    UUID id(UUID id);
}
