package com.app.loanservice.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.app.loanservice.model.Loan;
public interface LoanRepo extends JpaRepository<Loan, Long> { List<Loan> findByCustomerId(Long customerId); }
