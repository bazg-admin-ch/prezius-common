package ch.admin.bazg.prezius.common.domain.register;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class AgreementTypeTest {

    @ParameterizedTest(name = "When code = {0}, then return {1}")
    @MethodSource("agreementTypesProvider")
    void getByCode_shouldReturnCorrectAgreementType(final String code, final AgreementType expectedType) {
        // when
        final AgreementType result = AgreementType.getByCode(code);

        // then
        assertThat(result).isEqualTo(expectedType);
    }

    private static Stream<Arguments> agreementTypesProvider() {
        return Stream.of(
                Arguments.of("CA", AgreementType.AGREEMENT_TYPE_ONE),
                Arguments.of("HA", AgreementType.AGREEMENT_TYPE_TWO),
                Arguments.of("UNKNOWN", null),
                Arguments.of(null, null)
        );
    }
}
