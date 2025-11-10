package com.finalproject.hotelmanagementsystem.controller;

import com.finalproject.hotelmanagementsystem.model.Customer;
import com.finalproject.hotelmanagementsystem.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public String listCustomers(Model model) {
        model.addAttribute("customers", customerService.findAll());
        model.addAttribute("customer", new Customer()); // Add a new 'customer' to the model for the form
        return "customers";
    }

    @GetMapping("new")
    public String showAddCustomerForm(Model model) {
        model.addAttribute("customer", new Customer()); // Add a new 'customer' to the model for the form
        return "customers_form"; // Make sure you have the form in your 'customers' view
    }


    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Customer customer = customerService.findById(id);
        if (customer == null) {
            return "redirect:/customers";

        }
        model.addAttribute("customer", customer); // Add the existing customer to the model for the form
        model.addAttribute("customers", customerService.findAll()); // Also add the list of customers
        return "customers_form"; // Make sure you have the form in your 'customers' view
    }
    

    @PostMapping
    public String saveCustomer(@ModelAttribute("customer") Customer customer, BindingResult result, Model model) {
        validatePhoneNumber(customer.getPhoneNumber(), result);
        if (result.hasErrors()) {
            model.addAttribute("customers", customerService.findAll());
            return "customers_form"; // Display the form directly with errors
        }

        try {
            customerService.save(customer);
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error saving customer: " + e.getMessage());
            model.addAttribute("customers", customerService.findAll());
            return "customers_form"; // Stay on the form and show the error message
        }

        return "redirect:/customers";
    }

    @PostMapping("update/{id}")
    public String updateCustomer(@PathVariable("id") Long id, @ModelAttribute("customer") Customer customer, BindingResult result, Model model) {
        validatePhoneNumber(customer.getPhoneNumber(), result);
        if (result.hasErrors()) {
            model.addAttribute("customers", customerService.findAll());
            return "customers_form";
        }
        customerService.save(customer);
        return "redirect:/customers";
    }

    private void validatePhoneNumber(String phoneNumber, BindingResult result) {
        if (phoneNumber != null && !phoneNumber.matches("\\d{9,}")) {
            result.addError(new FieldError("customer", "phoneNumber", "Phone number must be at least 9 digits"));
        }
    }

    @GetMapping("delete/{id}")
    public String deleteCustomer(@PathVariable("id") Long id) {
        customerService.deleteById(id);
        return "redirect:/customers";
    }
}