package com.daniel.roomreservation.service;

import com.daniel.roomreservation.dto.ReservationDTO;
import com.daniel.roomreservation.model.Reservation;
import com.daniel.roomreservation.model.ReservationState;
import com.daniel.roomreservation.model.Room;
import com.daniel.roomreservation.model.User;
import com.daniel.roomreservation.repository.ReservationRepository;
import com.daniel.roomreservation.repository.RoomRepository;
import com.daniel.roomreservation.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private UserRepository userRepository;

    public Reservation createReservation(ReservationDTO dto){
        User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));
        Room room = roomRepository.findById(dto.getRoomId()).orElseThrow(() -> new RuntimeException("Room not found"));
        if(!room.isAvailable()){
            throw new RuntimeException("The room isn't available");
        }

        if(user.getActiveReservations() >= 1){
            throw new RuntimeException("The user can't have more than 1 active reservations");
        }
        Reservation reservation = new Reservation();

        reservation.setState(ReservationState.PENDING);
        reservation.setUser(user);
        reservation.setRoom(room);
        user.setActiveReservations(user.getActiveReservations() + 1);

        userRepository.save(user);
        return  reservationRepository.save(reservation);
    }

    public Reservation confirmReservation(Integer idReservation){
        Reservation reservation = reservationRepository.findById(idReservation).orElseThrow(() -> new RuntimeException("Reservation not found"));
        Room room = roomRepository.findById(reservation.getRoom().getId()).orElseThrow(()-> new RuntimeException("Room not found"));

        if(reservation.getState() != ReservationState.PENDING){
            throw new RuntimeException("The reservation isn't pending");
        }
        room.setAvailable(false);

        reservation.setState(ReservationState.CONFIRMED);

        roomRepository.save(room);
        return reservationRepository.save(reservation);
    }

    public Reservation endReservation(Integer idReservation){
        Reservation reservation = reservationRepository.findById(idReservation).orElseThrow(()-> new RuntimeException("Reservation not found"));
        User user = userRepository.findById(reservation.getUser().getId()).orElseThrow(()-> new RuntimeException("User not found"));
        Room room = roomRepository.findById(reservation.getRoom().getId()).orElseThrow(()-> new RuntimeException("Room not found"));

        if(reservation.getState() != ReservationState.CONFIRMED){
            throw new RuntimeException("The reservation isn't confirmed");
        }

        reservation.setState(ReservationState.COMPLETED);
        room.setAvailable(true);
        user.setActiveReservations(user.getActiveReservations() - 1);

        roomRepository.save(room);
        userRepository.save(user);
        return reservationRepository.save(reservation);

    }

public Reservation cancelReservation(Integer idReservation){
    Reservation reservation = reservationRepository.findById(idReservation).orElseThrow(()-> new RuntimeException("Reservation not found"));
    User user = userRepository.findById(reservation.getUser().getId()).orElseThrow(()-> new RuntimeException("User not found"));
    Room room = roomRepository.findById(reservation.getRoom().getId()).orElseThrow(()-> new RuntimeException("Room not found"));

    if(reservation.getState() != ReservationState.PENDING){
        throw new RuntimeException("The reservation isn't pending");
    }

    reservation.setState(ReservationState.CANCELLED);
    room.setAvailable(true);
    user.setActiveReservations(user.getActiveReservations() - 1);

    roomRepository.save(room);
    userRepository.save(user);
    return reservationRepository.save(reservation);
}

}
