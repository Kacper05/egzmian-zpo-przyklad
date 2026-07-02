package pl.egzamin.wypozyczalnia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.egzamin.wypozyczalnia.model.Car;

import java.time.LocalDate;
import java.util.List;

public interface CarRepository extends JpaRepository<Car, Integer> {

    @Query("SELECT c FROM Car c WHERE NOT EXISTS (" +
            "SELECT r FROM Reservation r " +
            "WHERE r.car = c " +
            "AND r.status <> 'CANCELLED' " +
            "AND r.dateFrom <= :dateTo " +
            "AND r.dateTo >= :dateFrom)")
    List<Car> findAvailableCars(@Param("dateFrom") LocalDate dateFrom,
                                @Param("dateTo") LocalDate dateTo);


}
