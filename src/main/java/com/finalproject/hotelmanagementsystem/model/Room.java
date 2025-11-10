package com.finalproject.hotelmanagementsystem.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "ROOM")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String number;
    private String type;
    private boolean isAvailable;
    private double price;
    @OneToMany(mappedBy = "room", fetch = FetchType.LAZY)
    private Set<Booking> bookings = new HashSet<>();

    // Constructors
    public Room() {
        isAvailable = true;
    }

    public Room(String number, String type, double price, boolean isAvailable) {
        this.number = number;
        this.type = type;
        this.isAvailable = isAvailable;
        this.price = price;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // toString, equals, and hashCode methods

//    @Override
//    public String toString() {
//        return "Room{" +
//                "id=" + id +
//                ", number='" + number + '\'' +
//                ", type='" + type + '\'' +
//                ", isAvailable=" + isAvailable +
//                ", price=" + price +
//                ", bookings=" + bookings +
//                '}';
//    }
}