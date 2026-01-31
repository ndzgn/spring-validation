package learn.spring_boot.validation.controller;

import jakarta.validation.Valid;
import learn.spring_boot.validation.entity.Car;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    @PostMapping
    public ResponseEntity<Car> createCar(@Valid @RequestBody Car car)
    {
        return new ResponseEntity<>(car, HttpStatus.CREATED);
    }
}
