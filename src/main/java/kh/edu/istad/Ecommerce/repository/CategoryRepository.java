
package kh.edu.istad.Ecommerce.repository;

import kh.edu.istad.Ecommerce.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
}
