package com.daniel.roomreservation.controller;

import com.daniel.roomreservation.dto.ReservationDTO;
import com.daniel.roomreservation.model.Reservation;
import com.daniel.roomreservation.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationService service;

    @PostMapping("/create")
    public Reservation createReservation(@RequestBody ReservationDTO dto) {
        return service.createReservation(dto);
    }

    @PostMapping("/confirm")
    public Reservation confirmReservation(@RequestBody Integer idReservation) {
        return service.confirmReservation(idReservation);
    }

    @PostMapping("/end")
    public Reservation endReservation(@RequestBody Integer idReservation) {
        return service.endReservation(idReservation);
    }

    @PostMapping("/cancel/{idReservation}")
    public Reservation cancelReservation(@PathVariable Integer idReservation) {
        return service.cancelReservation(idReservation);
    }

}
