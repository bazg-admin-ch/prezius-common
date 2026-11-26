package ch.admin.bazg.prezius.common.domain.register;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class MarkTypeTest {

    @ParameterizedTest(name = "When code = {0}, then return {1}")
    @MethodSource("markTypesProvider")
    void getByCode_shouldReturnCorrectLicenceType(final String code, final MarkType expectedType) {
        // when
        final MarkType result = MarkType.getByCode(code);

        // then
        assertThat(result).isEqualTo(expectedType);
    }

    private static Stream<Arguments> markTypesProvider() {
        return Stream.of(
                Arguments.of("RM", MarkType.RESPONSIBILITY_MARK),
                Arguments.of("MM", MarkType.MELTERS_MARK),
                Arguments.of("IM", MarkType.INDIVIDUAL_MELTERS_MARK),
                Arguments.of("AM", MarkType.ASSAYERS_MARK),
                Arguments.of("CM", MarkType.COLLECTIVE_RESPONSIBILITY_MARK),
                Arguments.of("UNKNOWN", null),
                Arguments.of(null, null)
                        );
    }

}