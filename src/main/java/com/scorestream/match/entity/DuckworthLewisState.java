package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.DuckworthLewisStateSchema;
import com.scorestream.match.enums.InterruptionReason;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = DuckworthLewisStateSchema.TABLE_NAME,
        uniqueConstraints = {

                @UniqueConstraint(
                        name = DuckworthLewisStateSchema.UK_MATCH_INNINGS,
                        columnNames = {
                                DuckworthLewisStateSchema.COL_MATCH_ID,
                                DuckworthLewisStateSchema.COL_INNINGS_ID
                        }
                ),

                @UniqueConstraint(
                        name = DuckworthLewisStateSchema.UK_EXTERNAL_REF_ID,
                        columnNames =
                                DuckworthLewisStateSchema.COL_EXTERNAL_REF_ID
                )
        },

        indexes = {

                @Index(
                        name = DuckworthLewisStateSchema.IDX_MATCH,
                        columnList =
                                DuckworthLewisStateSchema.COL_MATCH_ID
                ),

                @Index(
                        name = DuckworthLewisStateSchema.IDX_INNINGS,
                        columnList =
                                DuckworthLewisStateSchema.COL_INNINGS_ID
                ),

                @Index(
                        name = DuckworthLewisStateSchema.IDX_INTERRUPTION_REASON,
                        columnList =
                                DuckworthLewisStateSchema.COL_INTERRUPTION_REASON
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(
        callSuper = true,
        onlyExplicitlyIncluded = true
)
public class DuckworthLewisState extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = DuckworthLewisStateSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = DuckworthLewisStateSchema.COL_INNINGS_ID,
            nullable = false
    )
    private Innings innings;

    @Column(
            name = DuckworthLewisStateSchema.COL_ORIGINAL_OVERS,
            precision = 5,
            scale = 1,
            nullable = false
    )
    private BigDecimal originalOvers;

    @Column(
            name = DuckworthLewisStateSchema.COL_REVISED_OVERS,
            precision = 5,
            scale = 1,
            nullable = false
    )
    private BigDecimal revisedOvers;

    @Column(
            name = DuckworthLewisStateSchema.COL_ORIGINAL_TARGET
    )
    private Integer originalTarget;

    @Column(
            name = DuckworthLewisStateSchema.COL_REVISED_TARGET
    )
    private Integer revisedTarget;

    @Column(
            name = DuckworthLewisStateSchema.COL_RESOURCES_REMAINING,
            precision = 5,
            scale = 2
    )
    private BigDecimal resourcesRemaining;

    @Enumerated(EnumType.STRING)
    @Column(
            name = DuckworthLewisStateSchema.COL_INTERRUPTION_REASON,
            nullable = false,
            length = DbLength.ENUM
    )
    private InterruptionReason interruptionReason;

    @Column(
            name = DuckworthLewisStateSchema.COL_INTERRUPTION_TIME,
            nullable = false
    )
    private LocalDateTime interruptionTime;

    @Column(
            name = DuckworthLewisStateSchema.COL_RESUMPTION_TIME
    )
    private LocalDateTime resumptionTime;

    @Column(
            name = DuckworthLewisStateSchema.COL_DESCRIPTION,
            length = DbLength.DESCRIPTION
    )
    private String description;

    @Column(
            name = DuckworthLewisStateSchema.COL_IS_ACTIVE,
            nullable = false
    )
    private boolean active;

    @Column(
            name = DuckworthLewisStateSchema.COL_IS_APPLIED,
            nullable = false
    )
    private boolean applied;

    @Column(
            name = DuckworthLewisStateSchema.COL_EXTERNAL_REF_ID,
            nullable = false,
            unique = true,
            updatable = false
    )
    private UUID externalRefId;

    @PrePersist
    private void prePersist() {

        if (this.externalRefId == null) {
            this.externalRefId = UUID.randomUUID();
        }

        validateDlsState();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        validateDlsState();
    }

    public void applyDlsTarget(
            Integer revisedTarget,
            BigDecimal revisedOvers,
            BigDecimal resourcesRemaining
    ) {

        if (revisedTarget != null && revisedTarget < 0) {
            throw new IllegalArgumentException(
                    "Revised target cannot be negative"
            );
        }

        this.revisedTarget = revisedTarget;
        this.revisedOvers = revisedOvers;
        this.resourcesRemaining = resourcesRemaining;
        this.applied = true;
    }

    public void resumeMatch(LocalDateTime resumptionTime) {

        if (resumptionTime == null) {
            throw new IllegalArgumentException(
                    "Resumption time is required"
            );
        }

        if (resumptionTime.isBefore(this.interruptionTime)) {
            throw new IllegalArgumentException(
                    "Resumption time cannot be before interruption time"
            );
        }

        this.resumptionTime = resumptionTime;
    }

    public boolean isInterrupted() {
        return this.interruptionTime != null
                && this.resumptionTime == null;
    }

    public boolean isResumed() {
        return this.resumptionTime != null;
    }

    public void deactivate() {
        this.active = false;
    }

    private void validateDlsState() {

        if (this.originalOvers == null
                || this.originalOvers.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalStateException(
                    "Original overs must be positive"
            );
        }

        if (this.revisedOvers == null
                || this.revisedOvers.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalStateException(
                    "Revised overs must be positive"
            );
        }

        if (this.revisedOvers.compareTo(this.originalOvers) > 0) {

            throw new IllegalStateException(
                    "Revised overs cannot exceed original overs"
            );
        }

        if (this.originalTarget != null
                && this.originalTarget < 0) {

            throw new IllegalStateException(
                    "Original target cannot be negative"
            );
        }

        if (this.revisedTarget != null
                && this.revisedTarget < 0) {

            throw new IllegalStateException(
                    "Revised target cannot be negative"
            );
        }

        if (this.resourcesRemaining != null
                && (
                this.resourcesRemaining.compareTo(BigDecimal.ZERO) < 0
                        || this.resourcesRemaining.compareTo(
                        BigDecimal.valueOf(100)
                ) > 0
        )) {

            throw new IllegalStateException(
                    "Resources remaining must be between 0 and 100"
            );
        }

        if (this.interruptionReason == null) {

            throw new IllegalStateException(
                    "Interruption reason is required"
            );
        }

        if (this.interruptionTime == null) {

            throw new IllegalStateException(
                    "Interruption time is required"
            );
        }

        if (this.resumptionTime != null
                && this.resumptionTime.isBefore(this.interruptionTime)) {

            throw new IllegalStateException(
                    "Resumption time cannot be before interruption time"
            );
        }

        if (match != null
                && innings != null
                && !match.equals(innings.getMatch())) {

            throw new IllegalStateException(
                    "DLS innings must belong to match"
            );
        }
    }
}