package com.eric.webbprojekt.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MaxActorsCsvValidator.class)
@Documented
public @interface MaxActorsCsv {
    String message() default "Maximum {max} actors allowed";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    int max() default 5;
}
