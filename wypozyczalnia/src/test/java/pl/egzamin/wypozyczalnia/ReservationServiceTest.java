package pl.egzamin.wypozyczalnia;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.egzamin.wypozyczalnia.model.Car;
import pl.egzamin.wypozyczalnia.repository.CarRepository;
import pl.egzamin.wypozyczalnia.repository.ReservationRepository;
import pl.egzamin.wypozyczalnia.services.ReservationService;
import pl.egzamin.wypozyczalnia.services.UserService;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    @Mock
    private CarRepository carRepository;

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private UserService userService;

    @InjectMocks
    private ReservationService reservationService;

    private Car testCar;

    @BeforeEach
    void setUp() {
        testCar = new Car();
        testCar.setId(1L);
        testCar.setBrand("Toyota Corolla");
        testCar.setCategory("kompakt");
        testCar.setPriceForDay(100.0);
    }

    @Test
    void shouldNotApplyDiscount_whenRentalPeriodIsThreeDaysOrLess() {
        // given
        when(carRepository.findById(1)).thenReturn(Optional.of(testCar));
        LocalDate dateFrom = LocalDate.of(2026, 7, 1);
        LocalDate dateTo = LocalDate.of(2026, 7, 4); // 3 dni

        // when
        double price = reservationService.calculatePrice(1L, dateFrom, dateTo, 30);

        // then
        assertThat(price).isEqualTo(300.0); // 100 * 3, brak zniżki, wiek >= 25
    }
}