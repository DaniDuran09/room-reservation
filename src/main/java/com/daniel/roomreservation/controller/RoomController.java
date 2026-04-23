package com.daniel.roomreservation.controller;

import com.daniel.roomreservation.model.Reservation;
import com.daniel.roomreservation.model.Room;
import com.daniel.roomreservation.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    @Autowired
    private RoomService service;

    @GetMapping("/search")
    public List<Room> findByAvailableTrueAndCapacityGreaterThanEqual(@RequestParam Integer capacity) {
        return service.findByAvailableTrueAndCapacityGreaterThanEqual(capacity);
    }
}
