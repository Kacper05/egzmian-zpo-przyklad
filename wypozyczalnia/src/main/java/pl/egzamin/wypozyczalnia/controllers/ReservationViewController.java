package pl.egzamin.wypozyczalnia.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.egzamin.wypozyczalnia.model.Car;
import pl.egzamin.wypozyczalnia.model.Reservation;
import pl.egzamin.wypozyczalnia.model.User;
import pl.egzamin.wypozyczalnia.services.ReservationService;
import pl.egzamin.wypozyczalnia.services.UserService;

import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
public class ReservationViewController {

    private final ReservationService reservationService;
    private final UserService userService;
    @PostMapping("/reservations/new")
    public String submitReservation(
            @RequestParam Long carId,
            @RequestParam LocalDate dateFrom,
            @RequestParam LocalDate dateTo,
            Authentication authentication,
            Model model) {

        Reservation reservation = new Reservation();
        Car car = new Car();
        car.setId(carId);
        reservation.setCar(car);
        reservation.setDateFrom(dateFrom);
        reservation.setDateTo(dateTo);

        try {
            Reservation saved = reservationService.addReservation(reservation, authentication.getName());
            model.addAttribute("reservation", saved);
            return "reservation-confirmation";
        } catch (IllegalStateException | IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("carId", carId);
            model.addAttribute("dateFrom", dateFrom);
            model.addAttribute("dateTo", dateTo);

            User user = userService.findByUsername(authentication.getName())
                    .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono użytkownika"));
            double estimatedPrice = reservationService.calculatePrice(carId, dateFrom, dateTo, user.getAge());
            model.addAttribute("estimatedPrice", estimatedPrice);

            return "reservation-form";
        }
    }
    @GetMapping("/reservations/new")
    public String showForm(
            @RequestParam Long carId,
            @RequestParam LocalDate dateFrom,
            @RequestParam LocalDate dateTo,
            Authentication authentication,
            Model model) {

        model.addAttribute("carId", carId);
        model.addAttribute("dateFrom", dateFrom);
        model.addAttribute("dateTo", dateTo);

        // NOWE: policz cenę na podstawie zalogowanego usera
        User user = userService.findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono użytkownika"));

        double estimatedPrice = reservationService.calculatePrice(carId, dateFrom, dateTo, user.getAge());
        model.addAttribute("estimatedPrice", estimatedPrice);

        return "reservation-form";
    }
}