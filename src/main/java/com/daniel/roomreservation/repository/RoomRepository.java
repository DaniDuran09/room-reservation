package com.daniel.roomreservation.repository;

import com.daniel.roomreservation.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Integer> {
    List<Room> findByAvailableTrueAndCapacityGreaterThanEqual(Integer capacity);
}
