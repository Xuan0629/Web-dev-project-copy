package com.finalproject.hotelmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.finalproject.hotelmanagementsystem.model.ProvidedService;

@Repository
public interface ProvidedServiceRepository extends JpaRepository<ProvidedService, Long> {
    // You can define custom query methods here if necessary
}

