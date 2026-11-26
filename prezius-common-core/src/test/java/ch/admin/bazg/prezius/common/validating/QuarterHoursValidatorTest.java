package ch.admin.bazg.prezius.common.validating;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class QuarterHoursValidatorTest {

    private final QuarterHoursValidator quarterHoursValidator = new QuarterHoursValidator();

    @CsvSource({"0", "0.25", "0.50", "0.75", "1", "1.25"})
    @ParameterizedTest(name = "The value {0} of input must be divisible by 0.25")
    void whenDivisibleByZeroDot25_returnTrue(final BigDecimal input) {
        assertThat(quarterHoursValidator.isValid(input, mock())).isTrue();
    }

    @CsvSource({"0.01", "0.15", "0.99", "0.74", "1.1", "99.99"})
    @ParameterizedTest(name = "The value {0} of input should not be valid because not divisible by 0.25")
    void whenNotDivisibleByZeroDot25WithoutRest_returnFalse(final BigDecimal input) {
        assertThat(quarterHoursValidator.isValid(input, mock())).isFalse();
    }

    @Test
    void whenInputIsNegative_returnFalse() {
        assertThat(quarterHoursValidator.isValid(BigDecimal.valueOf(-3.5), mock())).isFalse();
    }

    @Test
    void whenInputIsNull_returnTrue() {
        assertThat(quarterHoursValidator.isValid(null, mock())).isTrue();
    }
}
