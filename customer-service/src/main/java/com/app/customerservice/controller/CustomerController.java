package com.app.customerservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.app.customerservice.repo.CustomerRepo;
import com.app.customerservice.model.Customer;
import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    CustomerRepo repo;

    // GET ALL
    @GetMapping
    public List<Customer> all() {
        return repo.findAll();
    }

    // CREATE
    @PostMapping
    public Customer create(@RequestBody Customer c) {
        return repo.save(c);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Customer get(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id, @RequestBody Customer c) {
        c.setId(id);
        return repo.save(c);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
