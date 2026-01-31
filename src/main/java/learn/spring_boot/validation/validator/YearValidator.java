package learn.spring_boot.validation.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class YearValidator implements ConstraintValidator<ValidYear, Integer> {

    private int min_year;
    @Override
    public void initialize(ValidYear constraintAnnotation) {
        this.min_year = constraintAnnotation.min();

    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext constraintValidatorContext) {
        if (Objects.isNull(value)) return false;
        return value >= this.min_year && value <= LocalDate.now().getYear();
    }
}
