package ch.admin.bazg.prezius.common.domain.documents;

import ch.admin.bazg.prezius.common.domain.order.Tenant;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.ADDITIONAL_DOCUMENT;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.ADDITIONAL_INVOICE_DOCUMENTS;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.ANALYSIS_IDENTIFICATION_DOCUMENT;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.ANALYSIS_PROTOCOL;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.AUDIT_PROOF;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.AUDIT_REPORT;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.CERTIFICATE_REPORT;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.COMPLAINT_PROTOCOL;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.COST_SUMMARY;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.DRAWING;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.HALLMARKING_IDENTIFICATION_DOCUMENT;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.IMAGE;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.INVOICE;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.MATERIAL_CERTIFICATE;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentType.TEST_REPORT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DocumentTypeTest {

    @ParameterizedTest(name = "When documentSource {0}, then return {1}")
    @MethodSource("provideGetAllBySourceArguments")
    void getAllBySource(final DocumentSource documentSource, final List<DocumentType> expectedDocumentTypes) {
        assertThat(DocumentType.getAllBySource(documentSource)).isEqualTo(expectedDocumentTypes);
    }

    private static Stream<Arguments> provideGetAllBySourceArguments() {
        return Stream.of(
                Arguments.of(DocumentSource.HALLMARKING_ORDER, List.of(COST_SUMMARY, HALLMARKING_IDENTIFICATION_DOCUMENT)),
                Arguments.of(DocumentSource.HALLMARKING_POSITION,
                             List.of(CERTIFICATE_REPORT, COMPLAINT_PROTOCOL, IMAGE, MATERIAL_CERTIFICATE, DRAWING, ADDITIONAL_DOCUMENT)),
                Arguments.of(DocumentSource.ANALYSIS_ORDER, List.of(COST_SUMMARY, ANALYSIS_IDENTIFICATION_DOCUMENT)),
                Arguments.of(DocumentSource.ANALYSIS_POSITION, List.of(ADDITIONAL_DOCUMENT, TEST_REPORT)),
                Arguments.of(DocumentSource.ANALYSIS_SERIES, List.of(ANALYSIS_PROTOCOL)),
                Arguments.of(DocumentSource.INVOICE, List.of(INVOICE, ADDITIONAL_INVOICE_DOCUMENTS)),
                Arguments.of(DocumentSource.AUDIT_CASE, List.of(AUDIT_PROOF, AUDIT_REPORT))
                        );
    }

    @ParameterizedTest
    @CsvSource({
            "PLRGK, INVOICE, INVOICE",
            "APEAN, HALLMARKING_POSITION, CERTIFICATE_REPORT",
            "APEBP, HALLMARKING_POSITION, COMPLAINT_PROTOCOL",
            "APEQB, HALLMARKING_POSITION, IMAGE",
            "APGMZ, HALLMARKING_POSITION, MATERIAL_CERTIFICATE",
            "APGPZ, HALLMARKING_POSITION, DRAWING",
            "APGZD, HALLMARKING_POSITION, ADDITIONAL_DOCUMENT",
            "APKZB, ANALYSIS_ORDER, COST_SUMMARY",
            "APKZK, HALLMARKING_ORDER, COST_SUMMARY",
            "APKZB, ANALYSIS_ORDER, COST_SUMMARY",
            "APBGB, HALLMARKING_ORDER, HALLMARKING_IDENTIFICATION_DOCUMENT",
            "APBGK, HALLMARKING_ORDER, HALLMARKING_IDENTIFICATION_DOCUMENT",
            "ANBGB, ANALYSIS_ORDER, ANALYSIS_IDENTIFICATION_DOCUMENT",
            "ANBGK, ANALYSIS_ORDER, ANALYSIS_IDENTIFICATION_DOCUMENT",
            "ANPBK, ANALYSIS_POSITION, TEST_REPORT",
            "ANPBB, ANALYSIS_POSITION, TEST_REPORT",
            "ANPBK, ANALYSIS_SERIES, ANALYSIS_PROTOCOL",
            "ANPBB, ANALYSIS_SERIES, ANALYSIS_PROTOCOL",
            "MBAAB, REGISTRATION, ADDITIONAL_REGISTRATION_DOCUMENTS"
    })
    void getByCodeAndSource
            (final String code, final DocumentSource documentSource, final DocumentType expectedDocumentType) {
        final DocumentType docTypCommon = DocumentType.getByCodeAndSource(code, documentSource);
        assertThat(docTypCommon).isEqualTo(expectedDocumentType);
    }

    @Test
    void getByCodeAndSource_whenWrongCombination_thenReturnException() {
        assertThrows(IllegalArgumentException.class,
                     () -> DocumentType.getByCodeAndSource("ANPBB", DocumentSource.HALLMARKING_ORDER));
    }

    @ParameterizedTest(name = "When documentSource {0}, then return {1}")
    @MethodSource("provideGetAllBySourceForCharteraInputArguments")
    void getAllBySourceForCharteraInput(final DocumentSource documentSource, final List<DocumentType> expectedDocumentTypes) {
        assertThat(DocumentType.getAllBySourceForCharteraInput(documentSource)).isEqualTo(expectedDocumentTypes);
    }

    private static Stream<Arguments> provideGetAllBySourceForCharteraInputArguments() {
        return Stream.of(
                Arguments.of(DocumentSource.INVOICE, List.of(INVOICE, ADDITIONAL_INVOICE_DOCUMENTS)),
                Arguments.of(DocumentSource.HALLMARKING_POSITION,
                             List.of(CERTIFICATE_REPORT, COMPLAINT_PROTOCOL, IMAGE, MATERIAL_CERTIFICATE, DRAWING, ADDITIONAL_DOCUMENT)),
                Arguments.of(DocumentSource.ANALYSIS_POSITION, List.of(ADDITIONAL_DOCUMENT, TEST_REPORT)),
                Arguments.of(DocumentSource.ANALYSIS_SERIES, List.of(ANALYSIS_PROTOCOL))
                        );
    }

    @ParameterizedTest(name = "When documentType {0} and tenant {1}, then return {2}")
    @CsvSource({
            "ANALYSIS_PROTOCOL, BAZG, ANPBB",
            "ANALYSIS_PROTOCOL, NE, ANPBK",
            "ADDITIONAL_DOCUMENT, BAZG, APGZD",
            "ADDITIONAL_DOCUMENT, NE, APGZD",
            "ADDITIONAL_REGISTRATION_DOCUMENTS, BAZG, MBAAB",
            "ADDITIONAL_REGISTRATION_DOCUMENTS, NE, MBAAB",
            "AUDIT_PROOF, BAZG, MBGDB",
            "AUDIT_REPORT, BAZG, MBGDB",
            "APPLICATION_FORM, BAZG, MBGDB"
    })
    void getCodeByTenant_whenDocumentTypeAndTenantProvided_thenReturnExpectedCode(final DocumentType documentType, final Tenant tenant, final String expectedCode) {
        assertThat(documentType.getCodeByTenant(tenant)).isEqualTo(expectedCode);
    }

}
