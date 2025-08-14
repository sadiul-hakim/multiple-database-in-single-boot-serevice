package xyz.sadiulhakim.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.sadiulhakim.system.model.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Long> {
}
