package pl.egzamin.wypozyczalnia.services;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.egzamin.wypozyczalnia.model.Car;
import pl.egzamin.wypozyczalnia.repository.CarRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService{

    private final CarRepository carRepository;

    public List<Car> findAvailableCars(LocalDate dateFrom, LocalDate dateTo){
        return carRepository.findAvailableCars(dateFrom, dateTo);
    }
    public Car save(Car car) {
        return carRepository.save(car);
    }
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

}
