package ch.admin.bazg.prezius.common.domain.register;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum AgreementType implements RegistrationDetailType {
    AGREEMENT_TYPE_ONE("CA"),       // Vereinbarung über Konformitätsbewertung von zertifiziertem Material
    AGREEMENT_TYPE_TWO("HA");        // Vereinbarung über Punzierung beim Hersteller

    private final String code;

    public static AgreementType getByCode(final String code) {
        return Stream.of(AgreementType.values())
                     .filter(agreementType -> agreementType.getCode().equals(code))
                     .findFirst()
                     .orElse(null);
    }

    @Override
    public String getName() {
        return this.name();
    }

    @Override
    public RegistrationType getType() {
        return RegistrationType.AGREEMENT;
    }
}