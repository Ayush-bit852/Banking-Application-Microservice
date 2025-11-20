package com.app.customerservice.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.app.customerservice.model.Customer;
public interface CustomerRepo extends JpaRepository<Customer, Long> {}
