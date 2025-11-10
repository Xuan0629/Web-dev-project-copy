package com.finalproject.hotelmanagementsystem.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "BOOKING")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "customer_id")
    @ManyToOne
    @JoinColumn(name = "CUSTOMER_ID", referencedColumnName = "ID")
    private Customer customer;

    //    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "room_id")
    @ManyToOne
    @JoinColumn(name = "ROOM_ID", referencedColumnName = "ID")
    private Room room;
    @Column(name = "CHECK_IN_DATE")
    private LocalDate checkInDate;
    @Column(name = "CHECK_OUT_DATE")
    private LocalDate checkOutDate;
    @Column(name = "SPECIAL_REQUESTS")
    private String specialRequests;
    @ManyToMany
    @JoinTable(name = "BOOKING_PROVIDED_SERVICE",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "service_id"))
    private Set<ProvidedService> providedServices = new HashSet<>();

    // Constructors
    public Booking() {
    }

    public Booking(Customer customer, Room room, LocalDate checkInDate, LocalDate checkOutDate, String specialRequests) {
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.specialRequests = specialRequests;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public String getSpecialRequests() {
        return specialRequests;
    }

    public void setSpecialRequests(String specialRequests) {
        this.specialRequests = specialRequests;
    }

    // toString, equals, and hashCode methods

//    @Override
//    public String toString() {
//        return "Booking{" +
//                "id=" + id +
//                ", customer=" + customer +
//                ", room=" + room +
//                ", checkInDate=" + checkInDate +
//                ", checkOutDate=" + checkOutDate +
//                ", specialRequests='" + specialRequests + '\'' +
//                ", providedServices=" + providedServices +
//                '}';
//    }
}