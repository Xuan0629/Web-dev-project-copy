package com.finalproject.hotelmanagementsystem.repository;

import com.finalproject.hotelmanagementsystem.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // Here you can add any custom query methods if required
}

