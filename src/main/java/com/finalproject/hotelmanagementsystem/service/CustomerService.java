package com.finalproject.hotelmanagementsystem.service;

import java.util.List;

import com.finalproject.hotelmanagementsystem.model.Customer;
import com.finalproject.hotelmanagementsystem.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void save(Customer customer) {
        customerRepository.save(customer);
    }

    public Customer findById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        customerRepository.deleteById(id);
    }
    
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }
}
