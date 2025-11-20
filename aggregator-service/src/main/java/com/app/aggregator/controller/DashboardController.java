package com.app.aggregator.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import java.util.Map;
import java.util.HashMap;

@RestController
public class DashboardController {

    RestTemplate rest = new RestTemplate();

    @GetMapping("/dashboard/{id}")
    public Map<String, Object> dashboard(@PathVariable("id") Long id) {

        Map<String, Object> response = new HashMap<>();

        try {
            // CUSTOMER
            String customer = rest.getForObject("http://localhost:8082/customers/" + id, String.class);

            // LOANS
            String loans = rest.getForObject("http://localhost:8083/loans/customer/" + id, String.class);

            // ADD ONLY AVAILABLE SERVICES
            response.put("customer", customer);
            response.put("loans", loans);

        } catch (Exception e) {
            response.put("error", e.getMessage());
        }

        return response;
    }
}
