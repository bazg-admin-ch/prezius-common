package ch.admin.bazg.prezius.common.domain.register;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
class RegistrationDetailTypeFactory {

    private static final Map<String, RegistrationDetailType> BY_NAME =
            Stream.of(MarkType.values(), LicenceType.values(), AgreementType.values())
                  .flatMap(Arrays::stream)
                  .collect(Collectors.toUnmodifiableMap(
                          RegistrationDetailType::getName,
                          Function.identity(),
                          (a,b) -> { throw new IllegalStateException(
                                  "Duplicate name: " + a.getName() + " between " + a + " and " + b); }
                                                       ));

    public static Optional<RegistrationDetailType> fromName(String name) {
        return Optional.ofNullable(name)
                       .map(BY_NAME::get);
    }
}
