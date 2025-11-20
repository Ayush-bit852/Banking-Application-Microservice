package com.app.loanservice.model;
import jakarta.persistence.*;
@Entity
public class Loan {
    @Id @GeneratedValue
    private Long id;
    private Long customerId;
    private Double amount;
    private String status;
    // getters/setters
    public Long getId() {return id;} public void setId(Long id) {this.id=id;}
    public Long getCustomerId() {return customerId;} public void setCustomerId(Long customerId) {this.customerId=customerId;}
    public Double getAmount() {return amount;} public void setAmount(Double amount) {this.amount=amount;}
    public String getStatus() {return status;} public void setStatus(String status) {this.status=status;}
}
