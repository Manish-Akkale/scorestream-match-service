package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.ReviewEventSchema;
import com.scorestream.match.enums.ReviewDecision;
import com.scorestream.match.enums.ReviewType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = ReviewEventSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = ReviewEventSchema.UK_EXTERNAL_REF_ID,
                        columnNames = ReviewEventSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = ReviewEventSchema.IDX_MATCH,
                        columnList = ReviewEventSchema.COL_MATCH_ID
                ),
                @Index(
                        name = ReviewEventSchema.IDX_INNINGS,
                        columnList = ReviewEventSchema.COL_INNINGS_ID
                ),
                @Index(
                        name = ReviewEventSchema.IDX_TEAM,
                        columnList = ReviewEventSchema.COL_TEAM_ID
                ),
                @Index(
                        name = ReviewEventSchema.IDX_PLAYER,
                        columnList = ReviewEventSchema.COL_PLAYER_ID
                ),
                @Index(
                        name = ReviewEventSchema.IDX_DECISION,
                        columnList = ReviewEventSchema.COL_DECISION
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
public class ReviewEvent extends BaseEntity {

    /*
     * =========================================
     * MATCH / INNINGS / BALL
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = ReviewEventSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = ReviewEventSchema.COL_INNINGS_ID)
    private Innings innings;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = ReviewEventSchema.COL_BALL_EVENT_ID)
    private BallEvent ballEvent;

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    @Column(name = ReviewEventSchema.COL_TEAM_ID, nullable = false)
    private Long teamId;

    @Column(
            name = ReviewEventSchema.COL_TEAM_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String teamName;

    /*
     * =========================================
     * PLAYER SNAPSHOT
     * =========================================
     */

    @Column(name = ReviewEventSchema.COL_PLAYER_ID)
    private Long playerId;

    @Column(name = ReviewEventSchema.COL_PLAYER_NAME, length = DbLength.NAME)
    private String playerName;

    /*
     * =========================================
     * REVIEW DETAILS
     * =========================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = ReviewEventSchema.COL_TYPE,
            nullable = false,
            length = DbLength.ENUM
    )
    private ReviewType type;

    @Enumerated(EnumType.STRING)
    @Column(
            name = ReviewEventSchema.COL_DECISION,
            nullable = false,
            length = DbLength.ENUM
    )
    private ReviewDecision decision;

    @Column(
            name = ReviewEventSchema.COL_REASON,
            length = DbLength.DESCRIPTION
    )
    private String reason;

    /*
     * =========================================
     * BALL SNAPSHOT
     * =========================================
     */

    @Column(name = ReviewEventSchema.COL_OVER_NUMBER)
    private Integer overNumber;

    @Column(name = ReviewEventSchema.COL_BALL_NUMBER)
    private Integer ballNumber;

    @Column(name = ReviewEventSchema.COL_BALL_SEQUENCE)
    private Integer ballSequence;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(name = ReviewEventSchema.COL_IS_SUCCESSFUL, nullable = false)
    private boolean successful;

    @Column(name = ReviewEventSchema.COL_IS_ACTIVE, nullable = false)
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(
            name = ReviewEventSchema.COL_EXTERNAL_REF_ID,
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
        calculateSuccessFlag();
        validateReviewEvent();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        populateBallSnapshot();
        calculateSuccessFlag();
        validateReviewEvent();
    }

    /*
     * =========================================
     * DOMAIN METHODS
     * =========================================
     */

    public void updateDecision(
            ReviewDecision decision,
            String reason
    ) {
        this.decision = decision;
        this.reason = reason;
        calculateSuccessFlag();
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

    private void calculateSuccessFlag() {
        this.successful = this.decision == ReviewDecision.SUCCESSFUL;
    }

    private void validateReviewEvent() {
        validateRequiredFields();
        validateTeamAndPlayer();
        validateBallSnapshot();
        trimTextFields();
    }

    private void validateRequiredFields() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.teamId == null) {
            throw new IllegalStateException("Review team id is required");
        }

        if (this.teamName == null || this.teamName.isBlank()) {
            throw new IllegalStateException("Review team name is required");
        }

        if (this.type == null) {
            throw new IllegalStateException("Review type is required");
        }

        if (this.decision == null) {
            throw new IllegalStateException("Review decision is required");
        }
    }

    private void validateTeamAndPlayer() {
        if (!this.match.involvesTeam(this.teamId)) {
            throw new IllegalStateException("Review team does not belong to this match");
        }

        if (this.playerId != null && this.playerName != null && this.playerName.isBlank()) {
            throw new IllegalStateException("Review player name cannot be blank");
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
        this.playerName = trim(this.playerName);
        this.reason = trim(this.reason);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}