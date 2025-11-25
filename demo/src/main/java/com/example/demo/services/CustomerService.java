package com.example.demo.services;

import com.example.demo.entities.Customer;
import com.example.demo.repositories.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public boolean exists(String email) {
        return repository.existsById(email);
    }

    public Customer save(Customer customer) {
        return repository.save(customer);
    }

    public Optional<Customer> find(String email) {
        return repository.findById(email);
    }
}
