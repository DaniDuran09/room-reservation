package com.daniel.roomreservation.service;

import com.daniel.roomreservation.model.Reservation;
import com.daniel.roomreservation.model.Room;
import com.daniel.roomreservation.repository.ReservationRepository;
import com.daniel.roomreservation.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    @Autowired
    private RoomRepository repository;

    public List<Room> findByAvailableTrueAndCapacityGreaterThanEqual(Integer capacity) {
        return repository.findByAvailableTrueAndCapacityGreaterThanEqual(capacity);
    }
}
