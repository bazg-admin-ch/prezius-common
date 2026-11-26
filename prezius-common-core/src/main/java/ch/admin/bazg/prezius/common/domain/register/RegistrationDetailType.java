package ch.admin.bazg.prezius.common.domain.register;

public sealed interface RegistrationDetailType permits MarkType, LicenceType, AgreementType {

    String getName();
    String getCode();
    RegistrationType getType();

    static RegistrationDetailType fromName(final String name) {
        return RegistrationDetailTypeFactory.fromName(name).orElse(null);
    }
}
