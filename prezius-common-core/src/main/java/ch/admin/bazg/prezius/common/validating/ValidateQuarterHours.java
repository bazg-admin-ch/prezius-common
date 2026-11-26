package ch.admin.bazg.prezius.common.validating;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.CONSTRUCTOR;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.ElementType.TYPE_USE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Constraint(validatedBy = QuarterHoursValidator.class)
@Target({CONSTRUCTOR, FIELD, PARAMETER, TYPE_USE})
@Retention(RUNTIME)
@Documented
public @interface ValidateQuarterHours {
    String message() default "The value of the input must be divisible by 0.25";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
