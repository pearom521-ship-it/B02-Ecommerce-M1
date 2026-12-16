package kh.edu.istad.Ecommerce.repository;

import kh.edu.istad.Ecommerce.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRespository extends JpaRepository<Customer , Integer> {
}
