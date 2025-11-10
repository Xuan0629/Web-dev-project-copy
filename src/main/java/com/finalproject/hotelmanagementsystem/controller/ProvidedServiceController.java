package com.finalproject.hotelmanagementsystem.controller;

import com.finalproject.hotelmanagementsystem.model.ProvidedService;
import com.finalproject.hotelmanagementsystem.service.ProvidedServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/services")
public class ProvidedServiceController {

    private final ProvidedServiceService providedServiceService;

    @Autowired
    public ProvidedServiceController(ProvidedServiceService providedServiceService) {
        this.providedServiceService = providedServiceService;
    }

    @GetMapping
    public String listServices(Model model) {
        model.addAttribute("services", providedServiceService.findAll());
        model.addAttribute("service", new ProvidedService()); // Ensure 'service' is always in the model for the form
        return "services";
    }

    @GetMapping("/new")
    public String showServiceForm(Model model) {
        model.addAttribute("service", new ProvidedService()); // Provide a new 'service' for the form
        return "services_form";
    }

    @PostMapping
    public String saveService(@ModelAttribute("service") ProvidedService service, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("services", providedServiceService.findAll()); // Include the list if returning to the form
            return "services";
        }
        providedServiceService.save(service);
        return "redirect:/services";
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        ProvidedService service = providedServiceService.findById(id);
        if (service == null) {
            // Redirect or show an error page if the service doesn't exist
            return "redirect:/services";
        }
        model.addAttribute("service", service); // Provide 'service' to the model for the form
        model.addAttribute("services", providedServiceService.findAll()); // Also provide the list of services
        return "services_form";
    }

    @PostMapping("/update/{id}")
    public String updateService(@PathVariable("id") Long id, @ModelAttribute("service") ProvidedService service, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("services", providedServiceService.findAll()); // Include the list if returning to the form
            return "services";
        }
        providedServiceService.save(service);
        return "redirect:/services";
    }

    @GetMapping("/delete/{id}")
    public String deleteService(@PathVariable("id") Long id) {
        providedServiceService.deleteById(id);
        return "redirect:/services";
    }

}
