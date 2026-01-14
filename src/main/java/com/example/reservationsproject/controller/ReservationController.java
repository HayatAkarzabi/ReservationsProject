package com.example.reservationsproject.controller;

import com.example.reservationsproject.entities.Reservation;
import com.example.reservationsproject.services.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.getReservations();
    }

    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    @GetMapping("/availability")
    public boolean isAvailable(@RequestParam Long resourceId,
                               @RequestParam String start,
                               @RequestParam String end) {

        return reservationService.isReservationAvailable(
                resourceId,
                LocalDateTime.parse(start),
                LocalDateTime.parse(end)
        );
    }

    @PostMapping
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.createReservation(
                reservation.getUser().getId(),
                reservation.getResource().getId(),
                reservation.getStartTime(),
                reservation.getEndTime()
        );
    }


}