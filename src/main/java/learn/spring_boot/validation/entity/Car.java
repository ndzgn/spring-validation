package learn.spring_boot.validation.entity;


import jakarta.validation.constraints.*;
import learn.spring_boot.validation.validator.ValidYear;
import lombok.Data;

@Data
public class Car {

    @Pattern(regexp = "^[A-HJ-NPR-Z0-9]{17}$", message = "Invalid VIN")
    @NotEmpty
    private String vin;

    @NotBlank
    @Size(min = 2, max = 30, message = "Character's brand must be between 2 and 30")
    private String brand;

    @NotBlank
    @Size(min = 2, max = 30, message = "Character's model must be between 2 and 30")
    private String model;

    @ValidYear(message = "Invalid year")
    private int year;

    @PositiveOrZero(message = "Mileage can not be negative")
    private double mileage;

    @NotNull(message = "Price can not be null")
    @Positive(message = "Price must be positive")
    private Double price;
}
