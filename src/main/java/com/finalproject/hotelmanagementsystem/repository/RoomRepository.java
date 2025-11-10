package com.finalproject.hotelmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

import com.finalproject.hotelmanagementsystem.model.Room;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    // Here, you can define custom query methods if needed
    List<Room> findByIsAvailable(boolean isAvailable);

}

