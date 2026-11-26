package ch.admin.bazg.prezius.common.domain.documents;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum DocumentSource {
    ANALYSIS_ORDER("PRVEP"),
    ANALYSIS_POSITION("PRANP"),
    HALLMARKING_ORDER("PRVEP"),
    HALLMARKING_POSITION("PRAMP"),
    ANALYSIS_SERIES("PRANP"),
    INVOICE("PRVEP"),
    REGISTRATION_APPLICATION("PRBMP"),
    REGISTRATION("PRDMP"),
    AUDIT_CASE("PRBMP");

    private final String contextTypeId;
}
