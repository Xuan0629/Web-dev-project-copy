package com.finalproject.hotelmanagementsystem.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "PROVIDEDSERVICE")
public class ProvidedService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;
    private double price;

    private String description;
    private Long booking;
    @ManyToMany(mappedBy = "providedServices")
    private Set<Booking> bookings = new HashSet<>();

    // Constructors
    public ProvidedService() {
    }

    public ProvidedService(String serviceName, String description, double price, Booking booking) {
        this.serviceName = serviceName;
        this.description = description;
        this.price = price;
        this.booking = booking.getId();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Long getBooking() {
        return booking;
    }
// Please dont use this method in this way we are storing data in database
    // so uses the proper way to store data in database
    // booking is a object and you are trying to store it as a object.
//    public void setBooking(Booking booking) {
//        this.booking = booking.getId();
//    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setBooking(Long booking) {
        this.booking = booking;
    }
// toString, equals, and hashCode methods

//    @Override
//    public String toString() {
//        return "ProvidedService{" +
//                "id=" + id +
//                ", serviceName='" + serviceName + '\'' +
//                ", price=" + price +
//                ", description='" + description + '\'' +
//                ", booking=" + booking +
//                ", bookings=" + bookings +
//                '}';
//    }
}

