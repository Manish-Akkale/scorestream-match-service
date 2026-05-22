package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.PenaltyEventSchema;
import com.scorestream.match.enums.PenaltyType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = PenaltyEventSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = PenaltyEventSchema.UK_EXTERNAL_REF_ID,
                        columnNames = PenaltyEventSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = PenaltyEventSchema.IDX_MATCH,
                        columnList = PenaltyEventSchema.COL_MATCH_ID
                ),
                @Index(
                        name = PenaltyEventSchema.IDX_INNINGS,
                        columnList = PenaltyEventSchema.COL_INNINGS_ID
                ),
                @Index(
                        name = PenaltyEventSchema.IDX_TEAM,
                        columnList = PenaltyEventSchema.COL_TEAM_ID
                ),
                @Index(
                        name = PenaltyEventSchema.IDX_TYPE,
                        columnList = PenaltyEventSchema.COL_TYPE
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
public class PenaltyEvent extends BaseEntity {

    /*
     * =========================================
     * MATCH / INNINGS / BALL
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = PenaltyEventSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = PenaltyEventSchema.COL_INNINGS_ID)
    private Innings innings;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = PenaltyEventSchema.COL_BALL_EVENT_ID)
    private BallEvent ballEvent;

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    @Column(name = PenaltyEventSchema.COL_TEAM_ID, nullable = false)
    private Long teamId;

    @Column(
            name = PenaltyEventSchema.COL_TEAM_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String teamName;

    /*
     * =========================================
     * PENALTY DETAILS
     * =========================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = PenaltyEventSchema.COL_TYPE,
            nullable = false,
            length = DbLength.ENUM
    )
    private PenaltyType type;

    @Column(
            name = PenaltyEventSchema.COL_RUNS,
            nullable = false
    )
    private Integer runs;

    @Column(
            name = PenaltyEventSchema.COL_REASON,
            length = DbLength.DESCRIPTION
    )
    private String reason;

    /*
     * =========================================
     * BALL SNAPSHOT
     * =========================================
     */

    @Column(name = PenaltyEventSchema.COL_OVER_NUMBER)
    private Integer overNumber;

    @Column(name = PenaltyEventSchema.COL_BALL_NUMBER)
    private Integer ballNumber;

    @Column(name = PenaltyEventSchema.COL_BALL_SEQUENCE)
    private Integer ballSequence;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(name = PenaltyEventSchema.COL_IS_ACTIVE, nullable = false)
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(
            name = PenaltyEventSchema.COL_EXTERNAL_REF_ID,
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

        populateBallSnapshot();
        validatePenaltyEvent();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        populateBallSnapshot();
        validatePenaltyEvent();
    }

    /*
     * =========================================
     * DOMAIN METHODS
     * =========================================
     */

    public void updatePenalty(
            PenaltyType type,
            Integer runs,
            String reason
    ) {
        this.type = type;
        this.runs = runs;
        this.reason = reason;
    }

    public void deactivate() {
        this.active = false;
    }

    /*
     * =========================================
     * PRIVATE HELPERS
     * =========================================
     */

    private void populateBallSnapshot() {
        if (this.ballEvent == null) {
            return;
        }

        this.innings = this.ballEvent.getInnings();
        this.overNumber = this.ballEvent.getOverNumber();
        this.ballNumber = this.ballEvent.getBallNumber();
        this.ballSequence = this.ballEvent.getBallSequence();
    }

    private void validatePenaltyEvent() {
        validateRequiredFields();
        validateTeam();
        validateRuns();
        validateBallSnapshot();
        trimTextFields();
    }

    private void validateRequiredFields() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.teamId == null) {
            throw new IllegalStateException("Penalty team id is required");
        }

        if (this.teamName == null || this.teamName.isBlank()) {
            throw new IllegalStateException("Penalty team name is required");
        }

        if (this.type == null) {
            throw new IllegalStateException("Penalty type is required");
        }

        if (this.runs == null) {
            throw new IllegalStateException("Penalty runs are required");
        }
    }

    private void validateTeam() {
        if (!this.match.involvesTeam(this.teamId)) {
            throw new IllegalStateException(
                    "Penalty team does not belong to this match"
            );
        }
    }

    private void validateRuns() {
        if (this.runs < 0) {
            throw new IllegalStateException(
                    "Penalty runs cannot be negative"
            );
        }

        if (this.runs > 10) {
            throw new IllegalStateException(
                    "Penalty runs cannot exceed 10"
            );
        }
    }

    private void validateBallSnapshot() {
        if (this.overNumber != null && this.overNumber < 0) {
            throw new IllegalStateException("Over number cannot be negative");
        }

        if (this.ballNumber != null
                && (this.ballNumber < 1 || this.ballNumber > 6)) {
            throw new IllegalStateException("Ball number must be between 1 and 6");
        }

        if (this.ballSequence != null && this.ballSequence < 1) {
            throw new IllegalStateException("Ball sequence must be positive");
        }
    }

    private void trimTextFields() {
        this.teamName = trim(this.teamName);
        this.reason = trim(this.reason);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}