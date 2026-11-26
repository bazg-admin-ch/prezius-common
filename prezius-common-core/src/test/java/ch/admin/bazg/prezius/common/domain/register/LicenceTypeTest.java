package ch.admin.bazg.prezius.common.domain.register;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class LicenceTypeTest {

    @ParameterizedTest(name = "When code = {0}, then return {1}")
    @MethodSource("licenceTypesProvider")
    void getByCode_shouldReturnCorrectLicenceType(final String code, final LicenceType expectedType) {
        // when
        final LicenceType result = LicenceType.getByCode(code);

        // then
        assertThat(result).isEqualTo(expectedType);
    }

    private static Stream<Arguments> licenceTypesProvider() {
        return Stream.of(
                Arguments.of("ML", LicenceType.MELTERS_LICENCE),
                Arguments.of("IL", LicenceType.INDIVIDUAL_MELTERS_LICENCE),
                Arguments.of("AL", LicenceType.ASSAYER_LICENCE),
                Arguments.of("PL", LicenceType.PURCHASE_LICENCE),
                Arguments.of("PR", LicenceType.PURCHASE_REGISTRATION),
                Arguments.of("TL", LicenceType.ADDITIONAL_LICENCE_FOR_TRADING_IN_BANKING),
                Arguments.of("UNKNOWN", null),
                Arguments.of(null, null)
        );
    }
}
