package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.SuperOverSchema;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = SuperOverSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = SuperOverSchema.UK_MATCH_SUPER_OVER,
                        columnNames = {
                                SuperOverSchema.COL_MATCH_ID,
                                SuperOverSchema.COL_SUPER_OVER_NUMBER
                        }
                ),
                @UniqueConstraint(
                        name = SuperOverSchema.UK_EXTERNAL_REF_ID,
                        columnNames = SuperOverSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = SuperOverSchema.IDX_MATCH,
                        columnList = SuperOverSchema.COL_MATCH_ID
                ),
                @Index(
                        name = SuperOverSchema.IDX_INNINGS,
                        columnList = SuperOverSchema.COL_INNINGS_ID
                ),
                @Index(
                        name = SuperOverSchema.IDX_BATTING_TEAM,
                        columnList = SuperOverSchema.COL_BATTING_TEAM_ID
                ),
                @Index(
                        name = SuperOverSchema.IDX_BOWLING_TEAM,
                        columnList = SuperOverSchema.COL_BOWLING_TEAM_ID
                ),
                @Index(
                        name = SuperOverSchema.IDX_WINNER_TEAM,
                        columnList = SuperOverSchema.COL_WINNER_TEAM_ID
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
public class SuperOver extends BaseEntity {

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = SuperOverSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = SuperOverSchema.COL_INNINGS_ID,
            nullable = false
    )
    private Innings innings;

    /*
     * =========================================
     * TEAM SNAPSHOTS
     * =========================================
     */

    @Column(
            name = SuperOverSchema.COL_BATTING_TEAM_ID,
            nullable = false
    )
    private Long battingTeamId;

    @Column(
            name = SuperOverSchema.COL_BATTING_TEAM_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String battingTeamName;

    @Column(
            name = SuperOverSchema.COL_BOWLING_TEAM_ID,
            nullable = false
    )
    private Long bowlingTeamId;

    @Column(
            name = SuperOverSchema.COL_BOWLING_TEAM_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String bowlingTeamName;

    @Column(name = SuperOverSchema.COL_WINNER_TEAM_ID)
    private Long winnerTeamId;

    @Column(
            name = SuperOverSchema.COL_WINNER_TEAM_NAME,
            length = DbLength.NAME
    )
    private String winnerTeamName;

    /*
     * =========================================
     * SUPER OVER INFO
     * =========================================
     */

    @Column(
            name = SuperOverSchema.COL_SUPER_OVER_NUMBER,
            nullable = false
    )
    private Integer superOverNumber;

    @Column(
            name = SuperOverSchema.COL_RUNS,
            nullable = false
    )
    private Integer runs;

    @Column(
            name = SuperOverSchema.COL_WICKETS,
            nullable = false
    )
    private Integer wickets;

    @Column(
            name = SuperOverSchema.COL_BALLS,
            nullable = false
    )
    private Integer balls;

    @Column(
            name = SuperOverSchema.COL_RESULT_TEXT,
            length = DbLength.DESCRIPTION
    )
    private String resultText;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(
            name = SuperOverSchema.COL_IS_COMPLETED,
            nullable = false
    )
    private boolean completed;

    @Column(
            name = SuperOverSchema.COL_IS_ACTIVE,
            nullable = false
    )
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(
            name = SuperOverSchema.COL_EXTERNAL_REF_ID,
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
        populateTeamSnapshotsFromInnings();
        validateSuperOver();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        populateTeamSnapshotsFromInnings();
        validateSuperOver();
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

    public void addLegalBall() {
        if (this.completed) {
            throw new IllegalStateException("Super over already completed");
        }

        this.balls += 1;

        if (this.balls >= 6 || this.wickets >= 2) {
            this.completed = true;
        }
    }

    public void addWicket() {
        if (this.wickets >= 2) {
            throw new IllegalStateException("Maximum wickets reached in super over");
        }

        this.wickets += 1;

        if (this.wickets >= 2) {
            this.completed = true;
        }
    }

    public void declareWinner(
            Long winnerTeamId,
            String winnerTeamName,
            String resultText
    ) {
        if (winnerTeamId == null) {
            throw new IllegalArgumentException("Winner team id is required");
        }

        if (winnerTeamName == null || winnerTeamName.isBlank()) {
            throw new IllegalArgumentException("Winner team name is required");
        }

        if (!this.match.involvesTeam(winnerTeamId)) {
            throw new IllegalStateException("Winner team must belong to match");
        }

        this.winnerTeamId = winnerTeamId;
        this.winnerTeamName = winnerTeamName;
        this.resultText = resultText;
        this.completed = true;
    }

    public boolean isFinished() {
        return this.completed;
    }

    public void deactivate() {
        this.active = false;
    }

    /*
     * =========================================
     * PRIVATE HELPERS
     * =========================================
     */

    private void initializeDefaults() {
        if (this.runs == null) {
            this.runs = 0;
        }

        if (this.wickets == null) {
            this.wickets = 0;
        }

        if (this.balls == null) {
            this.balls = 0;
        }

        if (this.superOverNumber == null) {
            this.superOverNumber = 1;
        }
    }

    private void populateTeamSnapshotsFromInnings() {
        if (this.innings == null) {
            return;
        }

        this.battingTeamId = this.innings.getBattingTeamId();
        this.battingTeamName = this.innings.getBattingTeamName();

        this.bowlingTeamId = this.innings.getBowlingTeamId();
        this.bowlingTeamName = this.innings.getBowlingTeamName();
    }

    private void validateSuperOver() {
        validateRequiredFields();
        validateStatistics();
        validateTeams();
        trimTextFields();
    }

    private void validateRequiredFields() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.innings == null) {
            throw new IllegalStateException("Innings is required");
        }

        if (this.battingTeamId == null) {
            throw new IllegalStateException("Batting team id is required");
        }

        if (this.battingTeamName == null || this.battingTeamName.isBlank()) {
            throw new IllegalStateException("Batting team name is required");
        }

        if (this.bowlingTeamId == null) {
            throw new IllegalStateException("Bowling team id is required");
        }

        if (this.bowlingTeamName == null || this.bowlingTeamName.isBlank()) {
            throw new IllegalStateException("Bowling team name is required");
        }

        if (this.superOverNumber == null || this.superOverNumber < 1) {
            throw new IllegalStateException("Super over number must be positive");
        }
    }

    private void validateStatistics() {
        if (this.runs < 0 || this.wickets < 0 || this.balls < 0) {
            throw new IllegalStateException("Super over statistics cannot be negative");
        }

        if (this.wickets > 2) {
            throw new IllegalStateException("Super over wickets cannot exceed 2");
        }

        if (this.balls > 6) {
            throw new IllegalStateException("Super over balls cannot exceed 6");
        }
    }

    private void validateTeams() {
        if (this.battingTeamId.equals(this.bowlingTeamId)) {
            throw new IllegalStateException("Batting and bowling team cannot be same");
        }

        if (!this.match.involvesTeam(this.battingTeamId)) {
            throw new IllegalStateException("Batting team must belong to match");
        }

        if (!this.match.involvesTeam(this.bowlingTeamId)) {
            throw new IllegalStateException("Bowling team must belong to match");
        }

        if (this.winnerTeamId != null
                && !this.match.involvesTeam(this.winnerTeamId)) {
            throw new IllegalStateException("Winner team must belong to match");
        }
    }

    private void validateRuns(Integer runs) {
        if (runs == null || runs < 0) {
            throw new IllegalArgumentException("Runs cannot be negative");
        }
    }

    private void trimTextFields() {
        this.battingTeamName = trim(this.battingTeamName);
        this.bowlingTeamName = trim(this.bowlingTeamName);
        this.winnerTeamName = trim(this.winnerTeamName);
        this.resultText = trim(this.resultText);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}