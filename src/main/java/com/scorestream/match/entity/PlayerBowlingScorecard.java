package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.PlayerBowlingScorecardSchema;
import com.scorestream.match.enums.BowlingStatus;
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
@Table(name = PlayerBowlingScorecardSchema.TABLE_NAME, uniqueConstraints = {@UniqueConstraint(name = PlayerBowlingScorecardSchema.UK_INNINGS_BOWLER, columnNames = {PlayerBowlingScorecardSchema.COL_INNINGS_ID, PlayerBowlingScorecardSchema.COL_BOWLER_ID}), @UniqueConstraint(name = PlayerBowlingScorecardSchema.UK_EXTERNAL_REF_ID, columnNames = PlayerBowlingScorecardSchema.COL_EXTERNAL_REF_ID)}, indexes = {@Index(name = PlayerBowlingScorecardSchema.IDX_MATCH, columnList = PlayerBowlingScorecardSchema.COL_MATCH_ID), @Index(name = PlayerBowlingScorecardSchema.IDX_INNINGS, columnList = PlayerBowlingScorecardSchema.COL_INNINGS_ID), @Index(name = PlayerBowlingScorecardSchema.IDX_TEAM, columnList = PlayerBowlingScorecardSchema.COL_TEAM_ID), @Index(name = PlayerBowlingScorecardSchema.IDX_BOWLER, columnList = PlayerBowlingScorecardSchema.COL_BOWLER_ID), @Index(name = PlayerBowlingScorecardSchema.IDX_STATUS, columnList = PlayerBowlingScorecardSchema.COL_STATUS)})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class PlayerBowlingScorecard extends BaseEntity {

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = PlayerBowlingScorecardSchema.COL_MATCH_ID, nullable = false)
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = PlayerBowlingScorecardSchema.COL_INNINGS_ID, nullable = false)
    private Innings innings;

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    @Column(name = PlayerBowlingScorecardSchema.COL_TEAM_ID, nullable = false)
    private Long teamId;

    @Column(name = PlayerBowlingScorecardSchema.COL_TEAM_NAME, nullable = false, length = DbLength.NAME)
    private String teamName;

    /*
     * =========================================
     * BOWLER SNAPSHOT
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = PlayerBowlingScorecardSchema.COL_BOWLER_ID, nullable = false)
    private MatchPlayer bowler;

    @Column(name = PlayerBowlingScorecardSchema.COL_BOWLER_NAME, nullable = false, length = DbLength.NAME)
    private String bowlerName;

    /*
     * =========================================
     * STATUS
     * =========================================
     */

    @Enumerated(EnumType.STRING)
    @Column(name = PlayerBowlingScorecardSchema.COL_STATUS, nullable = false, length = DbLength.ENUM)
    private BowlingStatus status;

    /*
     * =========================================
     * BOWLING STATS
     * =========================================
     */

    @Column(name = PlayerBowlingScorecardSchema.COL_OVERS, precision = 5, scale = 1, nullable = false)
    private BigDecimal overs;

    @Column(name = PlayerBowlingScorecardSchema.COL_BALLS, nullable = false)
    private Integer balls;

    @Column(name = PlayerBowlingScorecardSchema.COL_MAIDENS, nullable = false)
    private Integer maidens;

    @Column(name = PlayerBowlingScorecardSchema.COL_RUNS_CONCEDED, nullable = false)
    private Integer runsConceded;

    @Column(name = PlayerBowlingScorecardSchema.COL_WICKETS, nullable = false)
    private Integer wickets;

    @Column(name = PlayerBowlingScorecardSchema.COL_DOT_BALLS, nullable = false)
    private Integer dotBalls;

    @Column(name = PlayerBowlingScorecardSchema.COL_WIDES, nullable = false)
    private Integer wides;

    @Column(name = PlayerBowlingScorecardSchema.COL_NO_BALLS, nullable = false)
    private Integer noBalls;

    @Column(name = PlayerBowlingScorecardSchema.COL_ECONOMY, precision = 6, scale = 2, nullable = false)
    private BigDecimal economy;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(name = PlayerBowlingScorecardSchema.COL_IS_ACTIVE, nullable = false)
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */
    @Column(name = PlayerBowlingScorecardSchema.COL_EXTERNAL_REF_ID, nullable = false, unique = true, updatable = false)
    private UUID externalRefId;

    @PrePersist
    private void prePersist() {
        if (this.externalRefId == null) {
            this.externalRefId = UUID.randomUUID();
        }

        if (this.status == null) {
            this.status = BowlingStatus.NOT_BOWLED;
        }

        initializeDefaults();

        this.overs = calculateOvers(this.balls);
        this.economy = calculateEconomy();

        validateBowlingScorecard();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        this.overs = calculateOvers(this.balls);
        this.economy = calculateEconomy();

        validateBowlingScorecard();
    }

    public void startBowling() {
        this.status = BowlingStatus.BOWLING;
    }

    public void addLegalDelivery(Integer runsConceded, boolean wicket) {
        validateRuns(runsConceded);

        this.balls += 1;
        this.runsConceded += runsConceded;

        if (runsConceded == 0) {
            this.dotBalls += 1;
        }

        if (wicket) {
            this.wickets += 1;
        }

        this.overs = calculateOvers(this.balls);
        this.economy = calculateEconomy();
        this.status = BowlingStatus.BOWLING;
    }

    public void addWide(Integer runs) {
        validateRuns(runs);

        this.wides += runs;
        this.runsConceded += runs;
        this.economy = calculateEconomy();
    }

    public void addNoBall(Integer runs) {
        validateRuns(runs);

        this.noBalls += runs;
        this.runsConceded += runs;
        this.economy = calculateEconomy();
    }

    public void incrementMaiden() {
        this.maidens += 1;
    }

    public void completeBowling() {
        this.status = BowlingStatus.COMPLETED;
        this.active = false;
    }

    public boolean hasBowled() {
        return this.balls > 0;
    }

    public boolean isFiveWicketHaul() {
        return this.wickets >= 5;
    }

    private void initializeDefaults() {
        if (this.overs == null) {
            this.overs = BigDecimal.ZERO.setScale(1, RoundingMode.HALF_UP);
        }

        if (this.balls == null) {
            this.balls = 0;
        }

        if (this.maidens == null) {
            this.maidens = 0;
        }

        if (this.runsConceded == null) {
            this.runsConceded = 0;
        }

        if (this.wickets == null) {
            this.wickets = 0;
        }

        if (this.dotBalls == null) {
            this.dotBalls = 0;
        }

        if (this.wides == null) {
            this.wides = 0;
        }

        if (this.noBalls == null) {
            this.noBalls = 0;
        }
    }

    private void validateBowlingScorecard() {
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
            throw new IllegalStateException("Bowling team id is required");
        }

        if (this.teamName == null || this.teamName.isBlank()) {
            throw new IllegalStateException("Bowling team name is required");
        }

        if (this.bowler == null) {
            throw new IllegalStateException("Bowler is required");
        }

        if (this.bowlerName == null || this.bowlerName.isBlank()) {
            throw new IllegalStateException("Bowler name is required");
        }

        if (this.status == null) {
            throw new IllegalStateException("Bowling status is required");
        }
    }

    private void validateTeamConsistency() {
        if (this.innings != null && this.teamId != null && !this.teamId.equals(this.innings.getBowlingTeamId())) {

            throw new IllegalStateException("Bowler team must match innings bowling team");
        }

        if (this.bowler != null && this.teamId != null && !this.teamId.equals(this.bowler.getTeamId())) {

            throw new IllegalStateException("Bowler must belong to bowling team");
        }
    }

    private void validateStatistics() {
        if (this.balls < 0 || this.maidens < 0 || this.runsConceded < 0 || this.wickets < 0 || this.dotBalls < 0 || this.wides < 0 || this.noBalls < 0) {

            throw new IllegalStateException("Bowling statistics cannot be negative");
        }

        if (this.wickets > 10) {
            throw new IllegalStateException("Wickets cannot exceed 10");
        }

        if (this.dotBalls > this.balls) {
            throw new IllegalStateException("Dot balls cannot exceed total balls");
        }

        if (this.maidens > calculateCompletedOvers(this.balls)) {
            throw new IllegalStateException("Maidens cannot exceed completed overs");
        }
    }

    private void validateRuns(Integer runs) {
        if (runs == null || runs < 0) {
            throw new IllegalArgumentException("Runs cannot be negative");
        }
    }

    private BigDecimal calculateOvers(Integer balls) {
        int safeBalls = balls == null ? 0 : balls;

        int completedOvers = safeBalls / 6;
        int remainingBalls = safeBalls % 6;

        return BigDecimal.valueOf(completedOvers + (remainingBalls / 10.0)).setScale(1, RoundingMode.HALF_UP);
    }

    private Integer calculateCompletedOvers(Integer balls) {
        return balls == null ? 0 : balls / 6;
    }

    private BigDecimal calculateEconomy() {
        if (this.balls == null || this.balls == 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        BigDecimal totalOvers = BigDecimal.valueOf(this.balls).divide(BigDecimal.valueOf(6), 2, RoundingMode.HALF_UP);

        return BigDecimal.valueOf(this.runsConceded).divide(totalOvers, 2, RoundingMode.HALF_UP);
    }

    private void trimTextFields() {
        this.teamName = trim(this.teamName);
        this.bowlerName = trim(this.bowlerName);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}