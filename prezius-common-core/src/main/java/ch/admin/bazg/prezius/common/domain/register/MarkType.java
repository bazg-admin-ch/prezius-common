package ch.admin.bazg.prezius.common.domain.register;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum MarkType implements RegistrationDetailType {
    RESPONSIBILITY_MARK("RM"),            // Verantwortlichkeitsmarke
    MELTERS_MARK("MM"),                   // Schmelzerzeichen
    INDIVIDUAL_MELTERS_MARK("IM"),        // Individuelles Schmelzerzeichen
    ASSAYERS_MARK("AM"),                  // Prüferzeichen
    COLLECTIVE_RESPONSIBILITY_MARK("CM"); // Kollektiv-Verantwortlichkeitsmarke

    private final String code;

    public static MarkType getByCode(final String code) {
        return Stream.of(MarkType.values())
                     .filter(markType -> markType.getCode().equals(code))
                     .findFirst()
                     .orElse(null);
    }

    @Override
    public String getName() {
        return this.name();
    }

    @Override
    public RegistrationType getType() {
        return RegistrationType.MARK;
    }
}