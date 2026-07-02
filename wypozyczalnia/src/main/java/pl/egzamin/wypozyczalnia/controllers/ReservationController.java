package pl.egzamin.wypozyczalnia.controllers;

import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pl.egzamin.wypozyczalnia.model.Reservation;
import pl.egzamin.wypozyczalnia.services.ReservationService;

import java.net.Authenticator;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<Reservation> addReservation(
            @RequestBody Reservation reservation,
            Authentication authentication) {

        String username = authentication.getName();
        Reservation saved = reservationService.addReservation(reservation, username);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/my")
    public ResponseEntity<List<Reservation>> getMyReservations(Authentication authentication) {
        String username = authentication.getName();

        List<Reservation> myReservations = reservationService.getReservationByUser(username);
        return ResponseEntity.ok(myReservations);

    }


}
