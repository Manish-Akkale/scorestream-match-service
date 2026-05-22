package com.scorestream.match.entity;

import com.scorestream.match.constant.schema.PowerplaySchema;
import com.scorestream.match.enums.PowerplayType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = PowerplaySchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = PowerplaySchema.UK_INNINGS_POWERPLAY_TYPE,
                        columnNames = {
                                PowerplaySchema.COL_INNINGS_ID,
                                PowerplaySchema.COL_TYPE
                        }
                ),
                @UniqueConstraint(
                        name = PowerplaySchema.UK_EXTERNAL_REF_ID,
                        columnNames = PowerplaySchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = PowerplaySchema.IDX_MATCH,
                        columnList = PowerplaySchema.COL_MATCH_ID
                ),
                @Index(
                        name = PowerplaySchema.IDX_INNINGS,
                        columnList = PowerplaySchema.COL_INNINGS_ID
                ),
                @Index(
                        name = PowerplaySchema.IDX_TYPE,
                        columnList = PowerplaySchema.COL_TYPE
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
public class Powerplay extends BaseEntity {

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = PowerplaySchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = PowerplaySchema.COL_INNINGS_ID,
            nullable = false
    )
    private Innings innings;

    /*
     * =========================================
     * POWERPLAY INFO
     * =========================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = PowerplaySchema.COL_TYPE,
            nullable = false,
            length = 30
    )
    private PowerplayType type;

    @Column(
            name = PowerplaySchema.COL_START_OVER,
            nullable = false
    )
    private Integer startOver;

    @Column(
            name = PowerplaySchema.COL_END_OVER,
            nullable = false
    )
    private Integer endOver;

    @Column(
            name = PowerplaySchema.COL_RUNS,
            nullable = false
    )
    private Integer runs;

    @Column(
            name = PowerplaySchema.COL_WICKETS,
            nullable = false
    )
    private Integer wickets;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(
            name = PowerplaySchema.COL_IS_ACTIVE,
            nullable = false
    )
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(
            name = PowerplaySchema.COL_EXTERNAL_REF_ID,
            nullable = false,
            unique = true,
            updatable = false
    )
    private UUID externalRefId;

    /*
     * =========================================
     * ENTITY LIFECYCLE
     * =========================================
     */

    @PrePersist
    private void prePersist() {
        if (this.externalRefId == null) {
            this.externalRefId = UUID.randomUUID();
        }

        initializeDefaults();
        validatePowerplay();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        validatePowerplay();
    }

    /*
     * =========================================
     * DOMAIN METHODS
     * =========================================
     */

    public void addRuns(Integer runs) {
        validateRuns(runs);
        this.runs += runs;
    }

    public void addWicket() {
        this.wickets += 1;
    }

    public void updateScore(
            Integer runs,
            Integer wickets
    ) {
        this.runs = runs;
        this.wickets = wickets;
    }

    public boolean isOverWithinPowerplay(Integer overNumber) {
        return overNumber != null
                && overNumber >= this.startOver
                && overNumber <= this.endOver;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    /*
     * =========================================
     * VALIDATION
     * =========================================
     */

    private void initializeDefaults() {
        if (this.runs == null) {
            this.runs = 0;
        }

        if (this.wickets == null) {
            this.wickets = 0;
        }
    }

    private void validatePowerplay() {
        validateRequiredFields();
        validateOvers();
        validateScore();
    }

    private void validateRequiredFields() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.innings == null) {
            throw new IllegalStateException("Innings is required");
        }

        if (this.type == null) {
            throw new IllegalStateException("Powerplay type is required");
        }

        if (this.startOver == null) {
            throw new IllegalStateException("Powerplay start over is required");
        }

        if (this.endOver == null) {
            throw new IllegalStateException("Powerplay end over is required");
        }
    }

    private void validateOvers() {
        if (this.startOver < 0) {
            throw new IllegalStateException("Powerplay start over cannot be negative");
        }

        if (this.endOver < this.startOver) {
            throw new IllegalStateException("Powerplay end over cannot be before start over");
        }
    }

    private void validateScore() {
        if (this.runs < 0 || this.wickets < 0) {
            throw new IllegalStateException("Powerplay score values cannot be negative");
        }

        if (this.wickets > 10) {
            throw new IllegalStateException("Powerplay wickets cannot exceed 10");
        }
    }

    private void validateRuns(Integer runs) {
        if (runs == null || runs < 0) {
            throw new IllegalArgumentException("Runs cannot be negative");
        }
    }
}