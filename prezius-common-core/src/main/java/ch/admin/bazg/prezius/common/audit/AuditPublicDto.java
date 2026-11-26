package ch.admin.bazg.prezius.common.audit;

import java.time.LocalDateTime;

public record AuditPublicDto(String fullName,
                             String preferredUsername,
                             boolean system,
                             LocalDateTime modifiedDate) {
}
