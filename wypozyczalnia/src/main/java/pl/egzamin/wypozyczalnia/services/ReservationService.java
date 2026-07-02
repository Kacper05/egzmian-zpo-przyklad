package pl.egzamin.wypozyczalnia.services;


import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.egzamin.wypozyczalnia.model.Car;
import pl.egzamin.wypozyczalnia.model.Reservation;
import pl.egzamin.wypozyczalnia.model.Status;
import pl.egzamin.wypozyczalnia.model.User;
import pl.egzamin.wypozyczalnia.repository.CarRepository;
import pl.egzamin.wypozyczalnia.repository.ReservationRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UserService userService;
    private final CarRepository carRepository;

    public double calculatePrice(Long carId, LocalDate dateFrom, LocalDate dateTo, int age) {
        Car car = carRepository.findById(Math.toIntExact(carId))
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono auta o id: " + carId));

        double price = car.getPriceForDay();
        int reservationPeriod = (int) ChronoUnit.DAYS.between(dateFrom, dateTo);

        price = price * reservationPeriod;
        if (reservationPeriod > 7) { price = price * 0.8; }
        else if (reservationPeriod > 3) { price = price * 0.9; }
        if (age < 25) { price += 300; }

        return price;
    }








    public Reservation addReservation(Reservation reservation, String username) {

        Optional<User> userOpt = userService.findByUsername(username);
        if (userOpt.isEmpty()) {
            throw new IllegalArgumentException("Nie znaleziono użytkownika: " + username);
        }
        User user = userOpt.get();

        LocalDate dateFrom = reservation.getDateFrom();
        LocalDate dateTo = reservation.getDateTo();
        Long carId = reservation.getCar().getId();

        boolean hasOverlap = reservationRepository.existsOverlappingReservation(carId, dateFrom, dateTo);
        if (hasOverlap) {
            throw new IllegalStateException("Auto jest już zarezerwowane w tym terminie");
        }

        Car car = carRepository.findById(Math.toIntExact(carId))
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono auta o id: " + carId));

        double price = calculatePrice(carId, dateFrom, dateTo, user.getAge());

        reservation.setUser(user);
        reservation.setCar(car);
        reservation.setTotalPrice(price);
        reservation.setStatus(Status.PENDING);

        reservationRepository.save(reservation);
        return reservation;
    }

    public List<Reservation> getReservationByUser(String Username){
        return reservationRepository.findByUserUsername(Username);

    }



}
