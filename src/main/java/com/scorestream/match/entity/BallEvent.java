package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.BallEventSchema;
import com.scorestream.match.enums.BallType;
import com.scorestream.match.enums.ExtraType;
import com.scorestream.match.enums.WicketType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(name = BallEventSchema.TABLE_NAME, uniqueConstraints = {@UniqueConstraint(name = BallEventSchema.UK_INNINGS_SEQUENCE, columnNames = {BallEventSchema.COL_INNINGS_ID, BallEventSchema.COL_BALL_SEQUENCE}), @UniqueConstraint(name = BallEventSchema.UK_EXTERNAL_REF_ID, columnNames = BallEventSchema.COL_EXTERNAL_REF_ID)}, indexes = {@Index(name = BallEventSchema.IDX_MATCH, columnList = BallEventSchema.COL_MATCH_ID), @Index(name = BallEventSchema.IDX_INNINGS, columnList = BallEventSchema.COL_INNINGS_ID), @Index(name = BallEventSchema.IDX_BOWLER, columnList = BallEventSchema.COL_BOWLER_ID), @Index(name = BallEventSchema.IDX_STRIKER, columnList = BallEventSchema.COL_STRIKER_ID), @Index(name = BallEventSchema.IDX_WICKET, columnList = BallEventSchema.COL_IS_WICKET)})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class BallEvent extends BaseEntity {

    /*
     * =========================================
     * RELATIONSHIPS
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = BallEventSchema.COL_MATCH_ID, nullable = false)
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = BallEventSchema.COL_INNINGS_ID, nullable = false)
    private Innings innings;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = BallEventSchema.COL_STRIKER_ID, nullable = false)
    private MatchPlayer striker;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = BallEventSchema.COL_NON_STRIKER_ID, nullable = false)
    private MatchPlayer nonStriker;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = BallEventSchema.COL_BOWLER_ID, nullable = false)
    private MatchPlayer bowler;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = BallEventSchema.COL_DISMISSED_PLAYER_ID)
    private MatchPlayer dismissedPlayer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = BallEventSchema.COL_FIELDER_ID)
    private MatchPlayer fielder;

    /*
     * =========================================
     * BALL POSITION
     * =========================================
     */

    @Column(name = BallEventSchema.COL_OVER_NUMBER, nullable = false)
    private Integer overNumber;

    @Column(name = BallEventSchema.COL_BALL_NUMBER, nullable = false)
    private Integer ballNumber;

    @Column(name = BallEventSchema.COL_BALL_SEQUENCE, nullable = false)
    private Integer ballSequence;

    /*
     * =========================================
     * BALL TYPE
     * =========================================
     */

    @Enumerated(EnumType.STRING)
    @Column(name = BallEventSchema.COL_BALL_TYPE, nullable = false, length = DbLength.ENUM)
    private BallType ballType;

    @Enumerated(EnumType.STRING)
    @Column(name = BallEventSchema.COL_EXTRA_TYPE, nullable = false, length = DbLength.ENUM)
    private ExtraType extraType;

    @Enumerated(EnumType.STRING)
    @Column(name = BallEventSchema.COL_WICKET_TYPE, length = DbLength.ENUM)
    private WicketType wicketType;

    /*
     * =========================================
     * RUNS
     * =========================================
     */

    @Column(name = BallEventSchema.COL_BATSMAN_RUNS, nullable = false)
    private Integer batsmanRuns;

    @Column(name = BallEventSchema.COL_EXTRA_RUNS, nullable = false)
    private Integer extraRuns;

    @Column(name = BallEventSchema.COL_TOTAL_RUNS, nullable = false)
    private Integer totalRuns;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(name = BallEventSchema.COL_IS_LEGAL_DELIVERY, nullable = false)
    private boolean legalDelivery;

    @Column(name = BallEventSchema.COL_IS_WICKET, nullable = false)
    private boolean wicket;

    @Column(name = BallEventSchema.COL_IS_BOUNDARY, nullable = false)
    private boolean boundary;

    @Column(name = BallEventSchema.COL_IS_FREE_HIT, nullable = false)
    private boolean freeHit;

    /*
     * =========================================
     * COMMENTARY
     * =========================================
     */

    @Column(name = BallEventSchema.COL_COMMENTARY, length = DbLength.DESCRIPTION)
    private String commentary;

    /*
     * =========================================
     * EXTERNAL REFERENCES
     * =========================================
     */

    @Column(name = BallEventSchema.COL_EXTERNAL_REF_ID, nullable = false, unique = true, updatable = false)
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

        if (this.ballType == null) {
            this.ballType = BallType.NORMAL;
        }

        if (this.extraType == null) {
            this.extraType = ExtraType.NONE;
        }

        if (this.batsmanRuns == null) {
            this.batsmanRuns = 0;
        }

        if (this.extraRuns == null) {
            this.extraRuns = 0;
        }

        this.totalRuns = this.batsmanRuns + this.extraRuns;
        this.boundary = this.batsmanRuns == 4 || this.batsmanRuns == 6;

        validateBallEvent();
    }

    @PreUpdate
    private void preUpdate() {
        this.totalRuns = this.batsmanRuns + this.extraRuns;
        this.boundary = this.batsmanRuns == 4 || this.batsmanRuns == 6;

        validateBallEvent();
    }

    /*
     * =========================================
     * DOMAIN METHODS
     * =========================================
     */

    public void markAsWicket(WicketType wicketType, MatchPlayer dismissedPlayer, MatchPlayer fielder) {
        this.wicket = true;
        this.wicketType = wicketType;
        this.dismissedPlayer = dismissedPlayer;
        this.fielder = fielder;
    }

    public void updateCommentary(String commentary) {
        this.commentary = commentary;
    }

    public void markFreeHit() {
        this.freeHit = true;
    }

    public void removeFreeHit() {
        this.freeHit = false;
    }

    /*
     * =========================================
     * DOMAIN HELPERS
     * =========================================
     */

    public boolean isDotBall() {
        return this.totalRuns == 0 && !this.wicket;
    }

    public boolean isFour() {
        return this.batsmanRuns == 4;
    }

    public boolean isSix() {
        return this.batsmanRuns == 6;
    }

    public boolean isExtraBall() {
        return this.ballType == BallType.WIDE || this.ballType == BallType.NO_BALL || this.ballType == BallType.DEAD_BALL;
    }

    /*
     * =========================================
     * PRIVATE VALIDATION
     * =========================================
     */

    private void validateBallEvent() {

        if (overNumber == null || overNumber < 0) {
            throw new IllegalStateException("Over number cannot be negative");
        }

        if (ballNumber == null || ballNumber < 1 || ballNumber > 6) {
            throw new IllegalStateException("Ball number must be between 1 and 6");
        }

        if (ballSequence == null || ballSequence < 1) {
            throw new IllegalStateException("Ball sequence must be positive");
        }

        if (batsmanRuns < 0 || extraRuns < 0) {
            throw new IllegalStateException("Runs cannot be negative");
        }

        if (striker != null && nonStriker != null && striker.equals(nonStriker)) {

            throw new IllegalStateException("Striker and non-striker cannot be same");
        }

        if (wicket && wicketType == null) {
            throw new IllegalStateException("Wicket type is required when wicket is true");
        }

        if (!wicket && wicketType != null) {
            throw new IllegalStateException("Wicket type cannot exist without wicket");
        }

        if (dismissedPlayer != null && dismissedPlayer != striker && dismissedPlayer != nonStriker) {

            throw new IllegalStateException("Dismissed player must be striker or non-striker");
        }

        if (ballType == BallType.WIDE && extraType != ExtraType.WIDE) {

            throw new IllegalStateException("Wide ball must have WIDE extra type");
        }

        if (ballType == BallType.NO_BALL && extraType != ExtraType.NO_BALL) {

            throw new IllegalStateException("No ball must have NO_BALL extra type");
        }
    }
}