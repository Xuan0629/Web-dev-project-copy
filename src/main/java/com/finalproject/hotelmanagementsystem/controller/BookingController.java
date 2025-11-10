package com.finalproject.hotelmanagementsystem.controller;

import com.finalproject.hotelmanagementsystem.model.Booking;
import com.finalproject.hotelmanagementsystem.model.Customer;
import com.finalproject.hotelmanagementsystem.model.Room;
import com.finalproject.hotelmanagementsystem.repository.BookingRepository;
import com.finalproject.hotelmanagementsystem.service.BookingService;
import com.finalproject.hotelmanagementsystem.repository.CustomerRepository;
import com.finalproject.hotelmanagementsystem.repository.RoomRepository;
import com.finalproject.hotelmanagementsystem.service.CustomerService;
import com.finalproject.hotelmanagementsystem.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import java.time.LocalDate;
import java.util.List;

// for debug


@Controller
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final CustomerRepository customerRepository;
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;
    private final CustomerService customerService;
    private final RoomService roomService;
    // for debug
    // private static final Logger logger = LoggerFactory.getLogger(BookingController.class);

    @Autowired
    public BookingController(BookingService bookingService, CustomerRepository customerRepository, RoomRepository roomRepository,
                             BookingRepository bookingRepository, CustomerService customerService, RoomService roomService) {
        this.bookingService = bookingService;
        this.customerRepository = customerRepository;
        this.roomRepository = roomRepository;
        this.bookingRepository = bookingRepository;
        this.customerService = customerService;
        this.roomService = roomService;
    }

    @GetMapping
    public String listBookings(Model model) {
        model.addAttribute("bookings", bookingService.findAll());
        model.addAttribute("booking", new Booking());
        return "bookings";
    }


    @GetMapping("/new")
    public String showAddBookingForm(Model model) {
        // Fetch customers from the database
        List<Customer> customers = customerRepository.findAll();
        // Debug: Print customers to the console
//        logger.debug("Fetched customers: {}", customers);
        // Fetch rooms from the database
        List<Room> rooms = roomRepository.findAll();
        // Debug: Print rooms to the console
//        logger.debug("Fetched rooms: {}", rooms);
        // Add customers to the model, handle the case if none are found
        if (!customers.isEmpty()) {
            model.addAttribute("customers", customers);
        } else {
            // Consider adding an attribute to inform the user that no customers are available
            model.addAttribute("noCustomers", true);
        }

        // Add rooms to the model, handle the case if none are found
        if (!rooms.isEmpty()) {
            model.addAttribute("rooms", rooms);
        } else {
            // Consider adding an attribute to inform the user that no rooms are available
            model.addAttribute("noRooms", true);
        }

        // Add a new Booking object to the model to capture form input
        model.addAttribute("booking", new Booking());

        // Return the view for adding a new booking
        return "bookings_form";
        // return "bookings";
    }

    @PostMapping
//    public String saveBooking(@ModelAttribute Booking booking, @RequestParam("customer") Long customerId, @RequestParam("room") Long roomId) {
    public String saveBooking(@ModelAttribute Booking booking, @RequestParam("customer") Long customerId, @RequestParam("room") Long roomId, BindingResult result, Model model) {

        if (!validateBookingDates(booking.getCheckInDate(), booking.getCheckOutDate(), result)) {
            prepareModelAttributes(model);
            return "bookings_form"; // Stay on the form and show error messages
        }

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid customer Id:" + customerId));
        booking.setCustomer(customer);

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid room Id:" + roomId));
        room.setAvailable(false);
        booking.setRoom(room);

        bookingService.save(booking);
        return "redirect:/bookings";
    }

    private boolean validateBookingDates(LocalDate checkInDate, LocalDate checkOutDate, BindingResult result) {
        if (checkInDate != null && checkOutDate != null && checkInDate.isAfter(checkOutDate)) {
            result.rejectValue("checkInDate", "error.booking", "Check-in date must not be later than check-out date.");
            return false;
        }
        return true;
    }

    private void prepareModelAttributes(Model model) {
        List<Customer> customers = customerRepository.findAll();
        List<Room> rooms = roomRepository.findAll();
        model.addAttribute("customers", customers.isEmpty() ? null : customers);
        model.addAttribute("rooms", rooms.isEmpty() ? null : rooms);
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        List<Customer> customers = customerRepository.findAll();

        List<Room> rooms = roomRepository.findAll();
        if (!customers.isEmpty()) {
            model.addAttribute("customers", customers);
        } else {
            // Consider adding an attribute to inform the user that no customers are available
            model.addAttribute("noCustomers", true);
        }

        // Add rooms to the model, handle the case if none are found
        if (!rooms.isEmpty()) {
            model.addAttribute("rooms", rooms);
        } else {
            // Consider adding an attribute to inform the user that no rooms are available
            model.addAttribute("noRooms", true);
        }
        Booking booking = bookingService.findById(id);
        System.out.println("Booking: " + booking.getCustomer().getFirstName());
        System.out.println("Customers: " + customers);
        model.addAttribute("booking", booking);
        model.addAttribute("bookings", bookingService.findAll());
        return "bookings_form";
    }

    @PostMapping("/update/{id}")
//    public String updateBooking(@PathVariable("id") Long id, Booking booking) {
    public String updateBooking(@PathVariable("id") Long id, Booking booking, BindingResult result, Model model) {
        if (!validateBookingDates(booking.getCheckInDate(), booking.getCheckOutDate(), result)) {
            prepareModelAttributes(model);
            model.addAttribute("booking", booking);
            return "bookings_form"; // Stay on the form and show error messages
        }
        bookingService.save(booking); // This will update if the id is present
        return "redirect:/bookings";
    }

    @GetMapping("/delete/{id}")
    public String deleteBooking(@PathVariable("id") Long id) {
        Booking booking = bookingService.findById(id);
        Room room = booking.getRoom();
        room.setAvailable(true);
        bookingService.deleteById(id);

        return "redirect:/bookings";
    }
}
