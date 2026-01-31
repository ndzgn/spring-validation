package learn.spring_boot.validation.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.annotation.Annotation;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class YearValidatorTest {
    final YearValidator validator = new YearValidator();

    @Mock
    ConstraintValidatorContext context;

    private ValidYear createAnnotation(int min)
    {
        return new ValidYear(){
            /**
             * Returns the annotation interface of this annotation.
             *
             * @return the annotation interface of this annotation
             * @apiNote Implementation-dependent classes are used to provide
             * the implementations of annotations. Therefore, calling {@link
             * Object#getClass getClass} on an annotation will return an
             * implementation-dependent class. In contrast, this method will
             * reliably return the annotation interface of the annotation.
             * @see Enum#getDeclaringClass
             */
            @Override
            public Class<? extends Annotation> annotationType() {
                return ValidYear.class;
            }

            @Override
            public String message()
            {
                return "";
            }

            @Override
            public int min()
            {
                return min;
            }

            @Override
            public Class<?>[] groups() {
                return new Class[0];
            }

            @Override
            public Class<? extends Payload>[] payload() {
                return new Class[0];
            }
        };
    }

    @Test
    void shouldReturnTrueWhenYearIsValid() {
        ValidYear validYear = createAnnotation(2010);
        validator.initialize(validYear);
        assertTrue(validator.isValid(2023, context));
    }
}