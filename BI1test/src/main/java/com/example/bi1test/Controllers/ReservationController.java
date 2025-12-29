package com.example.bi1test.Controllers;

import com.example.bi1test.Domains.Reservation;
import com.example.bi1test.Services.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    @Autowired
    ReservationService reservationService;

    //PUT  (update the reservation)
    @PutMapping("/{idReservation}")
    public Reservation updateReservation(@PathVariable String idReservation, @RequestBody Reservation reservation) {
        reservation.setIdReservation(idReservation); //ensure the entity has the correct ID
        return reservationService.updateReservation(reservation);
    }

    //GET (view a single reservation based on the provided ID)
    @GetMapping("/{idReservation}")
    public Reservation getReservation(@PathVariable String idReservation) {
        return reservationService.retrieveReservation(idReservation);
    }

    //GET (view all reservations)
    @GetMapping
    public List<Reservation> getAllReservation() {
        return  reservationService.retrieveAllReservations();
    }


}
