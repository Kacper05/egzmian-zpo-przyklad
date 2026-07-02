package pl.egzamin.wypozyczalnia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.egzamin.wypozyczalnia.model.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

    @Query("SELECT COUNT(r) > 0 FROM Reservation r " +
            "WHERE r.car.id = :carId " +
            "AND r.status <> 'CANCELLED' " +
            "AND r.dateFrom <= :dateTo " +
            "AND r.dateTo >= :dateFrom")
    boolean existsOverlappingReservation(@Param("carId") Long carId,
                                         @Param("dateFrom") LocalDate dateFrom,
                                         @Param("dateTo") LocalDate dateTo);

    List<Reservation> findByUserUsername(String username);
}
