package com.finalproject.hotelmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.finalproject.hotelmanagementsystem.model.Booking;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // Custom query methods can be added here
}

