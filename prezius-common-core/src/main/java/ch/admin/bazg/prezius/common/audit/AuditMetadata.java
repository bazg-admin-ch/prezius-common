package ch.admin.bazg.prezius.common.audit;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

/**
 * An Embeddable class storing modification timestamp and user modifying the data.
 * Use as {@link Embedded} part of the entity.
 * <p>
 * Either apply {@code @EntityListeners(AuditingEntityListener.class)} to the entity class or implement custom logic updating this data for the entity.
 * <p>
 * {@link JeapAuthenticationAuditorAware} can be used to obtain user audit metadata
 */
@Embeddable
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditMetadata {

    @LastModifiedBy
    @Embedded
    private UserAuditMetadata modifiedBy;

    @LastModifiedDate
    @Column(name = "modified_at")
    private LocalDateTime modifiedDate;
}
