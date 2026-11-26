package ch.admin.bazg.prezius.common.domain.documents;

import ch.admin.bazg.prezius.common.domain.order.Tenant;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static ch.admin.bazg.prezius.common.domain.documents.DocumentSource.ANALYSIS_ORDER;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentSource.ANALYSIS_POSITION;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentSource.ANALYSIS_SERIES;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentSource.AUDIT_CASE;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentSource.HALLMARKING_ORDER;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentSource.HALLMARKING_POSITION;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentSource.REGISTRATION;
import static ch.admin.bazg.prezius.common.domain.documents.DocumentSource.REGISTRATION_APPLICATION;

@RequiredArgsConstructor
@Getter
public enum DocumentType {

    INVOICE("invoice", null, "PLRGK", List.of(DocumentSource.INVOICE), true, true, null),
    ADDITIONAL_INVOICE_DOCUMENTS("invoice", "MBGDB", null, List.of(DocumentSource.INVOICE), true, false, null),
    COST_SUMMARY("costsummary", "APKZB", "APKZK", List.of(ANALYSIS_ORDER, HALLMARKING_ORDER), false, true, null),
    HALLMARKING_IDENTIFICATION_DOCUMENT("identificationdocument", "APBGB", "APBGK", List.of(HALLMARKING_ORDER), false, true, null),
    ANALYSIS_IDENTIFICATION_DOCUMENT("identificationdocument", "ANBGB", "ANBGK", List.of(ANALYSIS_ORDER), false, true, null),
    CERTIFICATE_REPORT("report", "APEAN", "APEAN", List.of(HALLMARKING_POSITION), true, false, null),
    COMPLAINT_PROTOCOL("complaint", "APEBP", "APEBP", List.of(HALLMARKING_POSITION), true, false, null),
    IMAGE("image", "APEQB", "APEQB", List.of(HALLMARKING_POSITION), true, false, null),
    MATERIAL_CERTIFICATE("certificate", "APGMZ", "APGMZ", List.of(HALLMARKING_POSITION), true, false, null),
    DRAWING("drawing", "APGPZ", "APGPZ", List.of(HALLMARKING_POSITION), true, false, null),
    ADDITIONAL_DOCUMENT("document", "APGZD", "APGZD", List.of(HALLMARKING_POSITION, ANALYSIS_POSITION), true, false, null),
    TEST_REPORT("report", "ANPBB", "ANPBK", List.of(ANALYSIS_POSITION), true, true, null),
    ANALYSIS_PROTOCOL("report", "ANPBB", "ANPBK", List.of(ANALYSIS_SERIES), true, false, null),
    EXTRACT_OF_COMMERCIAL_REGISTER("application-document", "MBGDB", null, List.of(REGISTRATION_APPLICATION), true, false, 1), // Handlesregisterauszug
    PHYSICAL_MARK_IMAGE("application-document", "MBGDB", null, List.of(REGISTRATION_APPLICATION), true, false, 3), // Foto des Stempelplättchen mit den Einschlägen/Gravuren
    MARK_IMAGE("application-document", "MBGDB", null, List.of(REGISTRATION_APPLICATION), true, false, 2), // schwarz-weisses Markenbild
    APPLICATION_FORM("application-document", "MBGDB", null, List.of(REGISTRATION_APPLICATION), true, false, 2), // Gesuchsformular
    PROOFS_APPLICATION_FORM("application-document", "MBGDB", null, List.of(REGISTRATION_APPLICATION), true, false, 2), // Nachweise für Gesuchsformular
    ADDITIONAL_REGISTRATION_DOCUMENTS("registration-document", "MBAAB", "MBAAB", List.of(REGISTRATION), true, false, null),
    AUDIT_PROOF("audit-document", "MBGDB", null, List.of(AUDIT_CASE), true, false, 4),
    AUDIT_REPORT("audit-report", "MBGDB", null, List.of(AUDIT_CASE), true, false, 1),
    ;

    private final String role;
    private final String bazgCode;
    private final String neCode;
    private final List<DocumentSource> sources;
    private final boolean charteraInput;
    private final boolean charteraOutput;
    private final Integer displayOrder;

    public static List<DocumentType> getAllBySource(final DocumentSource source) {
        return Stream.of(DocumentType.values())
                     .filter(docType -> docType.getSources().contains(source))
                     .toList();
    }

    public static List<DocumentType> getAllBySourceForCharteraInput(final DocumentSource source) {
        return getAllBySource(source).stream()
                                     .filter(DocumentType::isCharteraInput)
                                     .toList();
    }

    public static DocumentType getByCodeAndSource(final String code, final DocumentSource documentSource) {
        return Stream.of(DocumentType.values())
                     .filter(docType -> docType.containsCode(code))
                     .filter(docType -> docType.getSources().contains(documentSource))
                     .findFirst()
                     .orElseThrow(() -> new IllegalArgumentException("DocumentType with code %s and documentSource %s does not exist"
                                                                             .formatted(code, documentSource)));
    }

    public String getCodeByTenant(final Tenant tenant) {
        return tenant == Tenant.BAZG ? this.bazgCode : this.neCode;
    }

    private boolean containsCode(final String code) {
        return Optional.ofNullable(bazgCode).map(c -> c.equals(code)).orElse(false)
                || Optional.ofNullable(neCode).map(c -> c.equals(code)).orElse(false);
    }
}
