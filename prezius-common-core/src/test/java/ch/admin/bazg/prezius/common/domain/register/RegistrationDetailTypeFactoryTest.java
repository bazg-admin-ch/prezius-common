package ch.admin.bazg.prezius.common.domain.register;

import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;

class RegistrationDetailTypeFactoryTest {

    @Test
    void fromName_whenValidMarkType_thenReturnRegistrationDetailType() {
        for (MarkType expectedValue : MarkType.values()) {
            Optional<RegistrationDetailType> result = RegistrationDetailTypeFactory.fromName(expectedValue.getName());
            assertThat(result)
                    .isPresent()
                    .contains(expectedValue);
        }
    }

    @Test
    void fromName_whenValidLicenceType_thenReturnRegistrationDetailType() {
        for (LicenceType expectedValue : LicenceType.values()) {
            Optional<RegistrationDetailType> result = RegistrationDetailTypeFactory.fromName(expectedValue.getName());
            assertThat(result)
                    .isPresent()
                    .contains(expectedValue);
        }
    }

    @Test
    void fromName_whenValidAgreementType_thenReturnRegistrationDetailType() {
        for (AgreementType expectedValue : AgreementType.values()) {
            Optional<RegistrationDetailType> result = RegistrationDetailTypeFactory.fromName(expectedValue.getName());
            assertThat(result)
                    .isPresent()
                    .contains(expectedValue);
        }
    }

    @Test
    void fromName_whenUnknownName_thenReturnEmpty() {
        assertThat(RegistrationDetailTypeFactory.fromName("___unknown___")).isEmpty();
    }

    @Test
    void fromName_whenNameIsNull_thenReturnEmpty() {
        assertThat(RegistrationDetailTypeFactory.fromName(null)).isEmpty();
    }


}