package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.MatchStateSchema;
import com.scorestream.match.enums.MatchPhase;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = MatchStateSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = MatchStateSchema.UK_MATCH_ID,
                        columnNames = MatchStateSchema.COL_MATCH_ID
                ),
                @UniqueConstraint(
                        name = MatchStateSchema.UK_EXTERNAL_REF_ID,
                        columnNames = MatchStateSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = MatchStateSchema.IDX_MATCH,
                        columnList = MatchStateSchema.COL_MATCH_ID
                ),
                @Index(
                        name = MatchStateSchema.IDX_INNINGS,
                        columnList = MatchStateSchema.COL_CURRENT_INNINGS_ID
                ),
                @Index(
                        name = MatchStateSchema.IDX_PHASE,
                        columnList = MatchStateSchema.COL_PHASE
                ),
                @Index(
                        name = MatchStateSchema.IDX_BATTING_TEAM,
                        columnList = MatchStateSchema.COL_BATTING_TEAM_ID
                ),
                @Index(
                        name = MatchStateSchema.IDX_BOWLING_TEAM,
                        columnList = MatchStateSchema.COL_BOWLING_TEAM_ID
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class MatchState extends BaseEntity {

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = MatchStateSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = MatchStateSchema.COL_CURRENT_INNINGS_ID)
    private Innings currentInnings;

    /*
     * =========================================
     * TEAM SNAPSHOTS
     * =========================================
     */

    @Column(name = MatchStateSchema.COL_BATTING_TEAM_ID)
    private Long battingTeamId;

    @Column(name = MatchStateSchema.COL_BATTING_TEAM_NAME, length = DbLength.NAME)
    private String battingTeamName;

    @Column(name = MatchStateSchema.COL_BOWLING_TEAM_ID)
    private Long bowlingTeamId;

    @Column(name = MatchStateSchema.COL_BOWLING_TEAM_NAME, length = DbLength.NAME)
    private String bowlingTeamName;

    /*
     * =========================================
     * CURRENT PLAYERS
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = MatchStateSchema.COL_STRIKER_ID)
    private MatchPlayer striker;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = MatchStateSchema.COL_NON_STRIKER_ID)
    private MatchPlayer nonStriker;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = MatchStateSchema.COL_BOWLER_ID)
    private MatchPlayer bowler;

    /*
     * =========================================
     * CURRENT SCORE STATE
     * =========================================
     */

    @Column(name = MatchStateSchema.COL_CURRENT_OVER, nullable = false)
    private Integer currentOver;

    @Column(name = MatchStateSchema.COL_CURRENT_BALL, nullable = false)
    private Integer currentBall;

    @Column(name = MatchStateSchema.COL_TOTAL_RUNS, nullable = false)
    private Integer totalRuns;

    @Column(name = MatchStateSchema.COL_TOTAL_WICKETS, nullable = false)
    private Integer totalWickets;

    @Enumerated(EnumType.STRING)
    @Column(
            name = MatchStateSchema.COL_PHASE,
            nullable = false,
            length = DbLength.ENUM
    )
    private MatchPhase phase;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(name = MatchStateSchema.COL_IS_ACTIVE, nullable = false)
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(
            name = MatchStateSchema.COL_EXTERNAL_REF_ID,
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

        if (this.phase == null) {
            this.phase = MatchPhase.NOT_STARTED;
        }

        initializeDefaults();
        validateMatchState();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        validateMatchState();
    }

    /*
     * =========================================
     * DOMAIN METHODS
     * =========================================
     */

    public void startInnings(
            Innings innings,
            MatchPlayer striker,
            MatchPlayer nonStriker,
            MatchPlayer bowler
    ) {
        validateInningsPlayers(
                innings,
                striker,
                nonStriker,
                bowler
        );

        this.currentInnings = innings;

        this.battingTeamId = innings.getBattingTeamId();
        this.battingTeamName = innings.getBattingTeamName();

        this.bowlingTeamId = innings.getBowlingTeamId();
        this.bowlingTeamName = innings.getBowlingTeamName();

        this.striker = striker;
        this.nonStriker = nonStriker;
        this.bowler = bowler;

        this.currentOver = 0;
        this.currentBall = 0;
        this.totalRuns = 0;
        this.totalWickets = 0;

        this.phase = MatchPhase.IN_PROGRESS;
        this.active = true;
    }

    public void changeStriker(MatchPlayer striker) {
        validateBatter(striker);
        this.striker = striker;
    }

    public void changeNonStriker(MatchPlayer nonStriker) {
        validateBatter(nonStriker);
        this.nonStriker = nonStriker;
    }

    public void changeBowler(MatchPlayer bowler) {
        validateBowler(bowler);
        this.bowler = bowler;
    }

    public void rotateStrike() {
        MatchPlayer oldStriker = this.striker;
        this.striker = this.nonStriker;
        this.nonStriker = oldStriker;
    }

    public void applyBallEvent(BallEvent ballEvent) {
        if (ballEvent == null) {
            throw new IllegalArgumentException("Ball event is required");
        }

        this.totalRuns += ballEvent.getTotalRuns();

        if (ballEvent.isWicket()) {
            this.totalWickets += 1;
        }

        if (ballEvent.isLegalDelivery()) {
            this.currentOver = ballEvent.getOverNumber();
            this.currentBall = ballEvent.getBallNumber();
        }
    }

    public void markInningsBreak() {
        this.phase = MatchPhase.INNINGS_BREAK;
    }

    public void completeMatch() {
        this.phase = MatchPhase.COMPLETED;
        this.active = false;
    }

    public boolean isInProgress() {
        return this.phase == MatchPhase.IN_PROGRESS;
    }

    /*
     * =========================================
     * VALIDATION
     * =========================================
     */

    private void initializeDefaults() {
        if (this.currentOver == null) {
            this.currentOver = 0;
        }

        if (this.currentBall == null) {
            this.currentBall = 0;
        }

        if (this.totalRuns == null) {
            this.totalRuns = 0;
        }

        if (this.totalWickets == null) {
            this.totalWickets = 0;
        }
    }

    private void validateMatchState() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.currentOver < 0 || this.currentBall < 0) {
            throw new IllegalStateException("Current over and ball cannot be negative");
        }

        if (this.totalRuns < 0 || this.totalWickets < 0) {
            throw new IllegalStateException("Runs and wickets cannot be negative");
        }

        if (this.totalWickets > 10) {
            throw new IllegalStateException("Total wickets cannot exceed 10");
        }

        if (this.phase == null) {
            throw new IllegalStateException("Match phase is required");
        }

        trimTextFields();
    }

    private void validateInningsPlayers(
            Innings innings,
            MatchPlayer striker,
            MatchPlayer nonStriker,
            MatchPlayer bowler
    ) {
        if (innings == null) {
            throw new IllegalStateException("Current innings is required");
        }

        if (striker == null) {
            throw new IllegalStateException("Striker is required");
        }

        if (nonStriker == null) {
            throw new IllegalStateException("Non-striker is required");
        }

        if (bowler == null) {
            throw new IllegalStateException("Bowler is required");
        }

        if (striker.getId().equals(nonStriker.getId())) {
            throw new IllegalStateException("Striker and non-striker cannot be same");
        }

        if (!striker.getTeamId().equals(innings.getBattingTeamId())
                || !nonStriker.getTeamId().equals(innings.getBattingTeamId())) {
            throw new IllegalStateException("Batters must belong to batting team");
        }

        if (!bowler.getTeamId().equals(innings.getBowlingTeamId())) {
            throw new IllegalStateException("Bowler must belong to bowling team");
        }
    }

    private void validateBatter(MatchPlayer batter) {
        if (batter == null) {
            throw new IllegalArgumentException("Batter is required");
        }

        if (this.battingTeamId != null
                && !batter.getTeamId().equals(this.battingTeamId)) {
            throw new IllegalArgumentException("Batter must belong to batting team");
        }
    }

    private void validateBowler(MatchPlayer bowler) {
        if (bowler == null) {
            throw new IllegalArgumentException("Bowler is required");
        }

        if (this.bowlingTeamId != null
                && !bowler.getTeamId().equals(this.bowlingTeamId)) {
            throw new IllegalArgumentException("Bowler must belong to bowling team");
        }
    }

    private void trimTextFields() {
        this.battingTeamName = trim(this.battingTeamName);
        this.bowlingTeamName = trim(this.bowlingTeamName);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}