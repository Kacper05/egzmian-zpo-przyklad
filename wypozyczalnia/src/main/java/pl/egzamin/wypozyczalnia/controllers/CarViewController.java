package pl.egzamin.wypozyczalnia.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.egzamin.wypozyczalnia.services.CarService;

import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
public class CarViewController {

    private final CarService carService;

    @GetMapping("/cars")
    public String showCars(
            @RequestParam(required = false) LocalDate dateFrom,
            @RequestParam(required = false) LocalDate dateTo,
            Model model) {

        model.addAttribute("dateFrom", dateFrom);
        model.addAttribute("dateTo", dateTo);

        if (dateFrom != null && dateTo != null) {
            model.addAttribute("cars", carService.findAvailableCars(dateFrom, dateTo));
        }

        return "cars";
    }
}