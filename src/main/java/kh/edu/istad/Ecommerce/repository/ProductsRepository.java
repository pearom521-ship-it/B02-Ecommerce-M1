package kh.edu.istad.Ecommerce.repository;

import kh.edu.istad.Ecommerce.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductsRepository extends JpaRepository<Products,String> {
}
