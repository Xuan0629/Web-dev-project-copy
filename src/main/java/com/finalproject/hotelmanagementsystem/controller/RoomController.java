package com.finalproject.hotelmanagementsystem.controller;

import com.finalproject.hotelmanagementsystem.model.Room;
import com.finalproject.hotelmanagementsystem.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService roomService;

    @Autowired
    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public String listRooms(Model model) {
        model.addAttribute("rooms", roomService.findAll());
        return "rooms";
    }

    @GetMapping("/available")
    public String listAvailableRooms(Model model) {
        model.addAttribute("availableRooms", roomService.findAvailableRooms(true));
        return "rooms";
    }

    @GetMapping("/new")
    public String showRoomForm(Model model) {
        Room room = new Room();
        model.addAttribute("room", room);
        return "rooms_form";
    }

    @PostMapping
    public String saveRoom(Room room, Model model) {
        try {
            roomService.save(room);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Error: Room number already exists.");
            model.addAttribute("room", room);
            return "rooms_form"; // Redirect back to the form with the error message
        }
        return "redirect:/rooms";
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Room room = roomService.findById(id);
        model.addAttribute("room", room);
        return "rooms_form";
    }
//  In case we want a separate update page. Now since we are using same form
//  this part is not needed

//    @PostMapping("/update/{id}")
//    public String updateRoom(@PathVariable("id") Long id, Room room) {
//        try {
//            roomService.save(room);
//        } catch (DataIntegrityViolationException e) {
//            return "redirect:/rooms/edit/{id}?error=exists";
//        }
//        return "redirect:/rooms";
//    }

    @GetMapping("/delete/{id}")
    public String deleteRoom(@PathVariable("id") Long id) {
        roomService.deleteById(id);
        return "redirect:/rooms";
    }
}
