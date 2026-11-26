package ch.admin.bazg.prezius.common.validating;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.math.BigDecimal;

class QuarterHoursValidator implements ConstraintValidator<ValidateQuarterHours, BigDecimal> {

    private static final Double QUARTER_HOURS_UNIT = 0.25;

    @Override
    public boolean isValid(final BigDecimal value, final ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        final BigDecimal[] quotientAndRemainder = value.divideAndRemainder(BigDecimal.valueOf(QUARTER_HOURS_UNIT));
        return quotientAndRemainder[0].compareTo(BigDecimal.ZERO) >= 0 && quotientAndRemainder[1].compareTo(BigDecimal.ZERO) == 0;
    }
}
