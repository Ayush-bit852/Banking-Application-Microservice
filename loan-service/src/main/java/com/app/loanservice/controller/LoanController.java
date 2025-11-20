package com.app.loanservice.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.app.loanservice.repo.LoanRepo;
import com.app.loanservice.model.Loan;
import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {
    @Autowired LoanRepo repo;
    @GetMapping
    public List<Loan> all() { return repo.findAll(); }
    @PostMapping
    public Loan create(@RequestBody Loan l) { return repo.save(l); }
    @GetMapping("/customer/{cid}")
    public List<Loan> byCustomer(@PathVariable Long cid) { return repo.findByCustomerId(cid); }
}
