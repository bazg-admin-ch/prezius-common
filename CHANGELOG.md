# Changelog

All notable changes to this project will be documented in this file.

## 4.12.3

- ALVA-225: Clarify the public contribution policy in the public README.

## 4.12.2

- Prepare the open-source publication (EMBAG): enable the jEAP open-source checks and add the publication metadata and files.

## 4.12.1

- ALVA-201: Check dependency licenses, generate third-party inventories and keep them current in pull requests. Dependency notices remain in their original JARs.

## 4.11.1

- ALVA-307: Use PRDMP registration contexts and MBAAB registration documents for BAZG and NE.

## 4.11.0

- Bump version for Release

## 4.8.0

- Bump version for Release

## 4.7.0

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.21.0 → 41.23.0 (minor)

## 4.6.0

### Dependencies

- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.18.0 → 41.21.0 (minor)
- **org.pitest:pitest-maven**: 1.30.0 → 1.30.1 (patch)

## 4.5.0

- Bump version for Release

## 4.4.0-SNAPSHOT

- Add DocumentSource AUDIT_CASE and DocumentTypes AUDIT_PROOF and AUDIT_REPORT

## 4.3.0

### Dependencies

- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 37.6.0 → 41.18.0 (major)
- **org.assertj:assertj-core**: 3.24.2 → 3.27.7 (minor)
- **org.awaitility:awaitility**: 3.0.0 → 3.1.6 (minor)
- **org.pitest:pitest-junit5-plugin**: 1.2.1 → 1.2.3 (patch)
- **org.pitest:pitest-maven**: 1.15.3 → 1.30.0 (minor)

## 4.2.0

- Add new DocumentType and DocumentSource

## 4.0.0

- Updated SpringBoot to version 4

## 3.26.0

- Link ADDITIONAL_INVOICE_DOCUMENTS to INVOICE DocumentSource so that it is created on invoice creation

## 3.25.0

- Added new DocumentTypes APPLICATION_FORM and PROOFS_APPLICATION_FORM

## 3.23.0

- Added new DocumentType ADDITIONAL_INVOICE_DOCUMENTS

## 3.20.0

- Added role and context type id to application documents

## 3.19.0

- Added ControlOffice.BAZG to ControlOffice enum

## 3.18.0

- Added OrderStatusPublicRestDto
- Added fetchOrderStatusByPositionId to the order client

## 3.17.0

- Added values to DocumentType for application registration (type VM)

## 3.16.2

- Add RegistrationDetailType.fromName ()

## 3.16.0

- Replace WebClient with RestClient

## 3.14.0

Changed config key for OrderRestProperties -> adapters.prezius.order
This is the new general config path defined in the github repos, so each microservice does not have to define it anymore.
When updating to this version please remove all old configs keys like:

- <i>adapters.prezius..</i>
- <i>adapters.datahub..</i>
- <i>prezius..</i>
- <i>datahub..</i>
-

Use only those:

- <i>adapter.prezius..</i>
- <i>adapter.datahub..</i>

## 3.13.0

- Change RegistrationSubType -> RegistrationDetailType and added AgreementType

## 3.12.0

- Added businessPartnerId in InputForCalculationFeeSummaryPublicRestDto

## 3.11.1

- Added codes for MarkType and LicenceType
- Added AgreementType

## 3.11.0

- Added MarkType and LicenceType

## 3.10.0

- Added setToDoneAt to AnalysisOrderPublicRestDto

## 3.9.0

- Added new fields to AnalysisBillingPublicRestDto

## 3.8.0

- Renamed fetchAnalysisOrdersByTypeAndStatusAndTenantAndMetals to searchAnalysisOrder
- Grouped parameters of searchAnalysisOrder into the record SearchAnalysisOrderInput
- Added businessOrderId and orderBusinessId to SearchAnalysisOrderInput

## 3.7.0

- Added flag "internal" to AnalysisType

## 3.6.0

- Added AnalysisOrderPublicRestDto.materialReceivedDate

## 3.5.0

- Added new Validator to validate quarter hours

## 3.4.0

- Added new DocumentSource Invoice to DocumentType

## 3.3.0

- Added helper method DocumentType.getCodeByTenant ()
- Fixed role of DocumentType.INVOICE to "invoice"

## 3.2.0

- Changed DocumentSource. Add DocumentSource.ANALYSIS_POSITION to DocumentType.ADDITIONAL_DOCUMENT

## 3.1.0

- Added order status COMPLETED_WITHOUT_INVOICING

## 3.0.0

- Upgrade jeap-spring-boot-parent 24.4.0 to 26.19.0

## 2.8.0

- Created PreziusMessageConsumer for kafka error handling and producing MessageProcessException with correct temporality

## 2.7.0

- Added missing fields to AnalysisOrderPublicRestDto : `analysisOption`, `arbitraryAnalysisNeeded`
- Added missing field to AnalysisPositionPublicRestDto : `deliveryCost`

## 2.6.0

- OrderApi make analysisType optional for fetchAnalysisOrdersByTypeAndStatusAndTenantAndMetals
- AnalysisPositionPublicRestDto extend with analysisDone boolean

## 2.5.0

- Added method hasOptions to AnalysisType
- Added fetchAnalysisOrderById, fetchAnalysisOrdersByTypeAndStatusAndTenant to orderClient

# 2.4.0

- Extended DocumentType with information about codes, sources and if it's needed for Chartera Output or Chartera Input. Services as the main source of truth for handlig any
  documents for Chartera

## 2.3.1

- Added missing field to HallmarkingPositionPublicRestDto : `tool`

## 2.3.0

- Added new fields to HallmarkingOrderPublicRestDto : `hallmarkingMethod`, `swissPunching`, `internationalPunching`

## 2.2.0

- Added domain enum OrderType, Metal and AnalysisOption

## 2.1.1

- Removed option BOTH from HallmarkingMethod. BOTH is only used for aggregated HallmarkingMethods

## 2.1.0

- Moved public enums to domain enums (should be used now by services)
- Added new fields to HallmarkingPositionPublicRestDto

## 2.0.0

- Removal of fields notContestedBatchCount and notContestedPieceCount from PositionPublicRestDto
- Renaming of OrderPublicRestDto and PositionPublicRestDto to HallmarkingOrderPublicRestDto and HallmarkingPositionPublicRestDto
- Split into the following submodules:
    - common-core: containing the most recent status
    - common-order-api-client: web-client to call prezius-order-service's public api and Methods for retrieving HallmarkingOrderPublicRestDto and HallmarkingPositionPublicRestDto
      by order resp. position id

## 1.28.0

- Added fields notContestedBatchCount and notContestedPieceCount to PositionPublicRestDto

## 1.27.1

- Added missing enum for AnalysisType

## 1.27.0

- Added AnalysisOrderPublicRestDto & AnalysisPositionPublicRestDto
- Added AnalysisType enum

## 1.26.0

- Added analysisOrderReference to PositionPublicRestDto

## 1.25.0

- Added certificateRequiredBySystem and certificateUploaded fields to PositionPublicRestDto

## 1.23.0

- Added new Enum DocumentType

## 1.22.0

- Added pieceCount to PositionCostDto in FeeSummaryPublicRestDto

## 1.21.1

- Bugfix: AuthorizationInfo.isAllowedToAccess () do not throw NullPointerException if businessPartnerId is null

## 1.21.0

- Added orderBusinessId field to OrderPublicRestDto and change the type of id to UUID
- Added orderId field to InputForCalculationFeeSummaryPublicRestDto

## 1.20.0

- Changes the type of AuditMetadata.modifiedDate to LocalDateTime from Instant
- Changes the type of AuditPublicDto.modifiedDate to LocalDateTime from Instant

## 1.19.0

- Added orderBusinessId field to PositionPublicRestDto

## 1.18.0

- Added PreziusDateTimeService

## 1.17.1

- Added Lombok Builder to InputForCalculationFeeSummaryPublicRestDto and FeeSummaryPublicRestDto
- Change Integer and Boolean to primitive datatype in ComplaintInput

## 1.17.0

- Added InputForCalculationFeeSummaryPublicRestDto and FeeSummaryPublicRestDto
- Added HallmarkingMethod, HallmarkingType and ExamStatus in publicEnum

## 1.14.0

- Update to Java 21

## 1.9.0

- Added OrderPublicRestDto & PositionPublicRestDto
- Added PublicEnum package with Enum needed for Position and Order

## 1.8.0

- Added auditing library for JPA entities

## 1.7.1

- Bugfix AuthorizationInfo.isAllowedToAccess () -> do not throw NullPointerException if intermediaryBp is null and businessPartner is not allowed
-

## 1.7.0

- Added abstract parent exception PreziusAccessDeniedException

## 1.4.0

- Added abstract parent exception PreziusBusinessLogicException, PreziusValidationException and PreziusNotFoundException

## 1.3.0

- PreziusAuthorizationService offers a method to generated a merged AuthorizationInfo for the case that a user can access a resource by different roles

## 1.2.0

- Added CustomsOffice enum

## 1.1.0

- Add Authorization helpers to handle the Tenant and BusinessPartner Authorization

## 1.0.0

- Kafka helpers like ExceptionHandler (with temporal/permanent), Acknowledge handling, idemptotence, sender

## [4.12.0] - 2026-11-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.34.0 → 41.38.0 (minor)
- **org.pitest:pitest-maven**: 1.30.1 → 1.30.2 (patch)

## [4.10.0] - 2026-11-08

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.29.1 → 41.34.0 (minor)

## [4.9.0] - 2026-11-01

### Dependencies
- **ch.admin.bazg.prezius:prezius-common**: 4.8.0-SNAPSHOT → 4.8.0 (patch)
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.23.0 → 41.29.1 (minor)
