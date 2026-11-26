package ch.admin.bazg.prezius.common.domain.register;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum LicenceType implements RegistrationDetailType {
    MELTERS_LICENCE("ML"),                          // Schmelzbewilligung
    INDIVIDUAL_MELTERS_LICENCE("IL"),               // Individuelle Schmelzbewilligung
    ASSAYER_LICENCE("AL"),                          // Berufsausübungsbewilligung als Handelsprüfer
    PURCHASE_LICENCE("PL"),                         // Ankaufsbewilligung
    PURCHASE_REGISTRATION("PR"),                    // Ankaufsregistrierung
    ADDITIONAL_LICENCE_FOR_TRADING_IN_BANKING("TL") // Zusätzliche Bewilligung für Handel mit Bankedelmetallen
    ;

    private final String code;

    public static LicenceType getByCode(final String code) {
        return Stream.of(LicenceType.values())
                     .filter(licenceType -> licenceType.getCode().equals(code))
                     .findFirst()
                     .orElse(null);
    }

    @Override
    public String getName() {
        return this.name();
    }

    @Override
    public RegistrationType getType() {
        return RegistrationType.LICENCE;
    }

}