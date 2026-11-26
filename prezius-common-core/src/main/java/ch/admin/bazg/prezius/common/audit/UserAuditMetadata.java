package ch.admin.bazg.prezius.common.audit;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAuditMetadata {

    @Column(name = "modified_by_full_name")
    private String fullName;

    @Column(name = "modified_by_preferred_username")
    private String preferredUsername;

    @Column(name = "modified_by_system")
    private boolean system;

    public static UserAuditMetadata ofUser(String fullName, String preferredUsername) {
        return new UserAuditMetadata(fullName, preferredUsername, false);
    }

    public static UserAuditMetadata ofSystem() {
        return new UserAuditMetadata(null, null, true);
    }
}
