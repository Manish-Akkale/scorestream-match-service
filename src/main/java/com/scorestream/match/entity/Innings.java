package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.InningsSchema;
import com.scorestream.match.enums.InningsStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = InningsSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = InningsSchema.UK_MATCH_INNINGS_NUMBER,
                        columnNames = {
                                InningsSchema.COL_MATCH_ID,
                                InningsSchema.COL_INNINGS_NUMBER
                        }
                ),
                @UniqueConstraint(
                        name = InningsSchema.UK_EXTERNAL_REF_ID,
                        columnNames = InningsSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = InningsSchema.IDX_MATCH,
                        columnList = InningsSchema.COL_MATCH_ID
                ),
                @Index(
                        name = InningsSchema.IDX_BATTING_TEAM,
                        columnList = InningsSchema.COL_BATTING_TEAM_ID
                ),
                @Index(
                        name = InningsSchema.IDX_BOWLING_TEAM,
                        columnList = InningsSchema.COL_BOWLING_TEAM_ID
                ),
                @Index(
                        name = InningsSchema.IDX_STATUS,
                        columnList = InningsSchema.COL_STATUS
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class Innings extends BaseEntity {

    /*
     * =========================================
     * MATCH
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = InningsSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    /*
     * =========================================
     * TEAM SNAPSHOTS
     * =========================================
     */

    @Column(name = InningsSchema.COL_BATTING_TEAM_ID, nullable = false)
    private Long battingTeamId;

    @Column(
            name = InningsSchema.COL_BATTING_TEAM_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String battingTeamName;

    @Column(name = InningsSchema.COL_BOWLING_TEAM_ID, nullable = false)
    private Long bowlingTeamId;

    @Column(
            name = InningsSchema.COL_BOWLING_TEAM_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String bowlingTeamName;

    /*
     * =========================================
     * INNINGS INFO
     * =========================================
     */

    @Column(name = InningsSchema.COL_INNINGS_NUMBER, nullable = false)
    private Integer inningsNumber;

    @Enumerated(EnumType.STRING)
    @Column(
            name = InningsSchema.COL_STATUS,
            nullable = false,
            length = DbLength.ENUM
    )
    private InningsStatus status;

    /*
     * =========================================
     * SCORE
     * =========================================
     */

    @Column(name = InningsSchema.COL_RUNS, nullable = false)
    private Integer runs;

    @Column(name = InningsSchema.COL_WICKETS, nullable = false)
    private Integer wickets;

    @Column(name = InningsSchema.COL_OVERS, nullable = false)
    private Integer overs;

    @Column(name = InningsSchema.COL_BALLS, nullable = false)
    private Integer balls;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(name = InningsSchema.COL_IS_ACTIVE, nullable = false)
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(
            name = InningsSchema.COL_EXTERNAL_REF_ID,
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

        if (this.status == null) {
            this.status = InningsStatus.NOT_STARTED;
        }

        initializeDefaults();
        validateInnings();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        validateInnings();
    }

    public void startInnings() {
        this.status = InningsStatus.IN_PROGRESS;
        this.active = true;
    }

    public void completeInnings() {
        this.status = InningsStatus.COMPLETED;
        this.active = false;
    }

    public void updateScore(
            Integer runs,
            Integer wickets,
            Integer overs,
            Integer balls
    ) {
        this.runs = runs;
        this.wickets = wickets;
        this.overs = overs;
        this.balls = balls;
    }

    public void addRuns(Integer runs) {
        if (runs == null || runs < 0) {
            throw new IllegalArgumentException("Runs cannot be negative");
        }

        this.runs += runs;
    }

    public void addWicket() {
        this.wickets += 1;
    }

    public void addLegalBall() {
        this.balls += 1;
        this.overs = this.balls / 6;
    }

    public boolean isCompleted() {
        return this.status == InningsStatus.COMPLETED;
    }

    public boolean isInProgress() {
        return this.status == InningsStatus.IN_PROGRESS;
    }

    private void initializeDefaults() {
        if (this.runs == null) {
            this.runs = 0;
        }

        if (this.wickets == null) {
            this.wickets = 0;
        }

        if (this.overs == null) {
            this.overs = 0;
        }

        if (this.balls == null) {
            this.balls = 0;
        }
    }

    private void validateInnings() {
        validateRequiredFields();
        validateTeams();
        validateScore();
        trimTextFields();
    }

    private void validateRequiredFields() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.inningsNumber == null || this.inningsNumber <= 0) {
            throw new IllegalStateException("Innings number must be positive");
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

        if (this.status == null) {
            throw new IllegalStateException("Innings status is required");
        }
    }

    private void validateTeams() {
        if (!this.match.involvesTeam(this.battingTeamId)) {
            throw new IllegalStateException("Batting team does not belong to this match");
        }

        if (!this.match.involvesTeam(this.bowlingTeamId)) {
            throw new IllegalStateException("Bowling team does not belong to this match");
        }

        if (this.battingTeamId.equals(this.bowlingTeamId)) {
            throw new IllegalStateException("Batting team and bowling team cannot be same");
        }
    }

    private void validateScore() {
        if (this.runs < 0 || this.wickets < 0 || this.overs < 0 || this.balls < 0) {
            throw new IllegalStateException("Innings score values cannot be negative");
        }

        if (this.wickets > 10) {
            throw new IllegalStateException("Wickets cannot exceed 10");
        }

        if (this.balls < this.overs * 6) {
            throw new IllegalStateException("Balls cannot be less than completed overs balls");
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