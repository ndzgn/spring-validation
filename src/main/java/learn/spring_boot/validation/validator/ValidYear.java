package learn.spring_boot.validation.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;


import java.lang.annotation.*;

@Documented //Rajouter a la javadoc
@Constraint(validatedBy = YearValidator.class) // la classe dans laquelle fera definie toute la logique
@Target({ElementType.FIELD}) //sur quoi est ce que l'on peut appliquer notre annotation, un ELementType
@Retention(RetentionPolicy.RUNTIME) // quand est ce que l'on doit utiliser notre annotation
public @interface ValidYear {
    String message() default "{jakarta.validation.constraints.ValidYear.message}";
    int min() default 2010;
    Class<?>[]  groups() default {};
    Class<? extends Payload>[] payload() default {};
}
