package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.PlayerBattingScorecardSchema;
import com.scorestream.match.enums.BattingStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

@Entity
@Table(name = PlayerBattingScorecardSchema.TABLE_NAME, uniqueConstraints = {@UniqueConstraint(name = PlayerBattingScorecardSchema.UK_INNINGS_BATTER, columnNames = {PlayerBattingScorecardSchema.COL_INNINGS_ID, PlayerBattingScorecardSchema.COL_BATTER_ID}), @UniqueConstraint(name = PlayerBattingScorecardSchema.UK_EXTERNAL_REF_ID, columnNames = PlayerBattingScorecardSchema.COL_EXTERNAL_REF_ID)}, indexes = {@Index(name = PlayerBattingScorecardSchema.IDX_MATCH, columnList = PlayerBattingScorecardSchema.COL_MATCH_ID), @Index(name = PlayerBattingScorecardSchema.IDX_INNINGS, columnList = PlayerBattingScorecardSchema.COL_INNINGS_ID), @Index(name = PlayerBattingScorecardSchema.IDX_TEAM, columnList = PlayerBattingScorecardSchema.COL_TEAM_ID), @Index(name = PlayerBattingScorecardSchema.IDX_BATTER, columnList = PlayerBattingScorecardSchema.COL_BATTER_ID), @Index(name = PlayerBattingScorecardSchema.IDX_STATUS, columnList = PlayerBattingScorecardSchema.COL_STATUS)})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class PlayerBattingScorecard extends BaseEntity {

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = PlayerBattingScorecardSchema.COL_MATCH_ID, nullable = false)
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = PlayerBattingScorecardSchema.COL_INNINGS_ID, nullable = false)
    private Innings innings;

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    @Column(name = PlayerBattingScorecardSchema.COL_TEAM_ID, nullable = false)
    private Long teamId;

    @Column(name = PlayerBattingScorecardSchema.COL_TEAM_NAME, nullable = false, length = DbLength.NAME)
    private String teamName;

    /*
     * =========================================
     * BATTER SNAPSHOT
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = PlayerBattingScorecardSchema.COL_BATTER_ID, nullable = false)
    private MatchPlayer batter;

    @Column(name = PlayerBattingScorecardSchema.COL_BATTER_NAME, nullable = false, length = DbLength.NAME)
    private String batterName;

    /*
     * =========================================
     * DISMISSAL SNAPSHOT
     * =========================================
     */

    @Column(name = PlayerBattingScorecardSchema.COL_BOWLER_ID)
    private Long bowlerId;

    @Column(name = PlayerBattingScorecardSchema.COL_BOWLER_NAME, length = DbLength.NAME)
    private String bowlerName;

    @Column(name = PlayerBattingScorecardSchema.COL_FIELDER_ID)
    private Long fielderId;

    @Column(name = PlayerBattingScorecardSchema.COL_FIELDER_NAME, length = DbLength.NAME)
    private String fielderName;

    @Column(name = PlayerBattingScorecardSchema.COL_DISMISSAL_TYPE, length = DbLength.ENUM)
    private String dismissalType;

    /*
     * =========================================
     * STATUS
     * =========================================
     */

    @Enumerated(EnumType.STRING)
    @Column(name = PlayerBattingScorecardSchema.COL_STATUS, nullable = false, length = DbLength.ENUM)
    private BattingStatus status;

    /*
     * =========================================
     * BATTING STATS
     * =========================================
     */

    @Column(name = PlayerBattingScorecardSchema.COL_RUNS, nullable = false)
    private Integer runs;

    @Column(name = PlayerBattingScorecardSchema.COL_BALLS, nullable = false)
    private Integer balls;

    @Column(name = PlayerBattingScorecardSchema.COL_FOURS, nullable = false)
    private Integer fours;

    @Column(name = PlayerBattingScorecardSchema.COL_SIXES, nullable = false)
    private Integer sixes;

    @Column(name = PlayerBattingScorecardSchema.COL_DOT_BALLS, nullable = false)
    private Integer dotBalls;

    @Column(name = PlayerBattingScorecardSchema.COL_STRIKE_RATE, precision = 6, scale = 2, nullable = false)
    private BigDecimal strikeRate;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(name = PlayerBattingScorecardSchema.COL_IS_ACTIVE, nullable = false)
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(name = PlayerBattingScorecardSchema.COL_EXTERNAL_REF_ID, nullable = false, unique = true, updatable = false)
    private UUID externalRefId;

    @PrePersist
    private void prePersist() {
        if (this.externalRefId == null) {
            this.externalRefId = UUID.randomUUID();
        }

        if (this.status == null) {
            this.status = BattingStatus.NOT_BATTED;
        }

        initializeDefaults();
        this.strikeRate = calculateStrikeRate();

        validateBattingScorecard();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        this.strikeRate = calculateStrikeRate();

        validateBattingScorecard();
    }

    public void startBatting() {
        this.status = BattingStatus.BATTING;
    }

    public void addRuns(Integer runs, boolean legalDelivery) {
        validateRuns(runs);

        this.runs += runs;

        if (legalDelivery) {
            this.balls += 1;

            if (runs == 0) {
                this.dotBalls += 1;
            }

            if (runs == 4) {
                this.fours += 1;
            }

            if (runs == 6) {
                this.sixes += 1;
            }
        }

        this.status = BattingStatus.BATTING;
        this.strikeRate = calculateStrikeRate();
    }

    public void markOut(String dismissalType, Long bowlerId, String bowlerName, Long fielderId, String fielderName) {
        if (dismissalType == null || dismissalType.isBlank()) {
            throw new IllegalArgumentException("Dismissal type is required");
        }

        this.dismissalType = dismissalType.trim().toUpperCase();
        this.bowlerId = bowlerId;
        this.bowlerName = trim(bowlerName);
        this.fielderId = fielderId;
        this.fielderName = trim(fielderName);
        this.status = BattingStatus.OUT;
        this.active = false;
    }

    public void retireHurt() {
        this.status = BattingStatus.RETIRED_HURT;
        this.active = false;
    }

    public boolean hasBatted() {
        return this.balls > 0 || this.runs > 0;
    }

    public boolean isHalfCentury() {
        return this.runs >= 50;
    }

    public boolean isCentury() {
        return this.runs >= 100;
    }

    private void initializeDefaults() {
        if (this.runs == null) {
            this.runs = 0;
        }

        if (this.balls == null) {
            this.balls = 0;
        }

        if (this.fours == null) {
            this.fours = 0;
        }

        if (this.sixes == null) {
            this.sixes = 0;
        }

        if (this.dotBalls == null) {
            this.dotBalls = 0;
        }

        if (this.strikeRate == null) {
            this.strikeRate = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
    }

    private void validateBattingScorecard() {
        validateRequiredFields();
        validateTeamConsistency();
        validateStatistics();
        trimTextFields();
    }

    private void validateRequiredFields() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.innings == null) {
            throw new IllegalStateException("Innings is required");
        }

        if (this.teamId == null) {
            throw new IllegalStateException("Batting team id is required");
        }

        if (this.teamName == null || this.teamName.isBlank()) {
            throw new IllegalStateException("Batting team name is required");
        }

        if (this.batter == null) {
            throw new IllegalStateException("Batter is required");
        }

        if (this.batterName == null || this.batterName.isBlank()) {
            throw new IllegalStateException("Batter name is required");
        }

        if (this.status == null) {
            throw new IllegalStateException("Batting status is required");
        }
    }

    private void validateTeamConsistency() {
        if (this.innings != null && this.teamId != null && !this.teamId.equals(this.innings.getBattingTeamId())) {

            throw new IllegalStateException("Batter team must match innings batting team");
        }

        if (this.batter != null && this.teamId != null && !this.teamId.equals(this.batter.getTeamId())) {

            throw new IllegalStateException("Batter must belong to batting team");
        }
    }

    private void validateStatistics() {
        if (this.runs < 0 || this.balls < 0 || this.fours < 0 || this.sixes < 0 || this.dotBalls < 0) {

            throw new IllegalStateException("Batting statistics cannot be negative");
        }

        if (this.dotBalls > this.balls) {
            throw new IllegalStateException("Dot balls cannot exceed total balls");
        }

        if ((this.fours * 4) + (this.sixes * 6) > this.runs) {
            throw new IllegalStateException("Boundary runs cannot exceed total runs");
        }
    }

    private void validateRuns(Integer runs) {
        if (runs == null || runs < 0) {
            throw new IllegalArgumentException("Runs cannot be negative");
        }
    }

    private BigDecimal calculateStrikeRate() {
        if (this.balls == null || this.balls == 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        return BigDecimal.valueOf(this.runs).multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(this.balls), 2, RoundingMode.HALF_UP);
    }

    private void trimTextFields() {
        this.teamName = trim(this.teamName);
        this.batterName = trim(this.batterName);
        this.bowlerName = trim(this.bowlerName);
        this.fielderName = trim(this.fielderName);
        this.dismissalType = trim(this.dismissalType);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}