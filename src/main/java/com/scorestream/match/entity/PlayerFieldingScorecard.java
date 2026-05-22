package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.PlayerFieldingScorecardSchema;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(name = PlayerFieldingScorecardSchema.TABLE_NAME, uniqueConstraints = {@UniqueConstraint(name = PlayerFieldingScorecardSchema.UK_INNINGS_FIELDER, columnNames = {PlayerFieldingScorecardSchema.COL_INNINGS_ID, PlayerFieldingScorecardSchema.COL_FIELDER_ID}), @UniqueConstraint(name = PlayerFieldingScorecardSchema.UK_EXTERNAL_REF_ID, columnNames = PlayerFieldingScorecardSchema.COL_EXTERNAL_REF_ID)}, indexes = {@Index(name = PlayerFieldingScorecardSchema.IDX_MATCH, columnList = PlayerFieldingScorecardSchema.COL_MATCH_ID), @Index(name = PlayerFieldingScorecardSchema.IDX_INNINGS, columnList = PlayerFieldingScorecardSchema.COL_INNINGS_ID), @Index(name = PlayerFieldingScorecardSchema.IDX_TEAM, columnList = PlayerFieldingScorecardSchema.COL_TEAM_ID), @Index(name = PlayerFieldingScorecardSchema.IDX_FIELDER, columnList = PlayerFieldingScorecardSchema.COL_FIELDER_ID)})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class PlayerFieldingScorecard extends BaseEntity {

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = PlayerFieldingScorecardSchema.COL_MATCH_ID, nullable = false)
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = PlayerFieldingScorecardSchema.COL_INNINGS_ID, nullable = false)
    private Innings innings;

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    @Column(name = PlayerFieldingScorecardSchema.COL_TEAM_ID, nullable = false)
    private Long teamId;

    @Column(name = PlayerFieldingScorecardSchema.COL_TEAM_NAME, nullable = false, length = DbLength.NAME)
    private String teamName;

    /*
     * =========================================
     * FIELDER SNAPSHOT
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = PlayerFieldingScorecardSchema.COL_FIELDER_ID, nullable = false)
    private MatchPlayer fielder;

    @Column(name = PlayerFieldingScorecardSchema.COL_FIELDER_NAME, nullable = false, length = DbLength.NAME)
    private String fielderName;

    /*
     * =========================================
     * FIELDING STATS
     * =========================================
     */

    @Column(name = PlayerFieldingScorecardSchema.COL_CATCHES, nullable = false)
    private Integer catches;

    @Column(name = PlayerFieldingScorecardSchema.COL_RUN_OUTS, nullable = false)
    private Integer runOuts;

    @Column(name = PlayerFieldingScorecardSchema.COL_STUMPINGS, nullable = false)
    private Integer stumpings;

    @Column(name = PlayerFieldingScorecardSchema.COL_DIRECT_HITS, nullable = false)
    private Integer directHits;

    @Column(name = PlayerFieldingScorecardSchema.COL_ASSISTED_RUN_OUTS, nullable = false)
    private Integer assistedRunOuts;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(name = PlayerFieldingScorecardSchema.COL_IS_ACTIVE, nullable = false)
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(name = PlayerFieldingScorecardSchema.COL_EXTERNAL_REF_ID, nullable = false, unique = true, updatable = false)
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
        populateSnapshots();
        validateFieldingScorecard();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        populateSnapshots();
        validateFieldingScorecard();
    }

    /*
     * =========================================
     * DOMAIN METHODS
     * =========================================
     */

    public void addCatch() {
        this.catches += 1;
    }

    public void addRunOut() {
        this.runOuts += 1;
    }

    public void addStumping() {
        this.stumpings += 1;
    }

    public void addDirectHit() {
        this.directHits += 1;
    }

    public void addAssistedRunOut() {
        this.assistedRunOuts += 1;
    }

    public Integer getTotalDismissals() {
        return this.catches + this.runOuts + this.stumpings;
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
        if (this.catches == null) {
            this.catches = 0;
        }

        if (this.runOuts == null) {
            this.runOuts = 0;
        }

        if (this.stumpings == null) {
            this.stumpings = 0;
        }

        if (this.directHits == null) {
            this.directHits = 0;
        }

        if (this.assistedRunOuts == null) {
            this.assistedRunOuts = 0;
        }
    }

    private void populateSnapshots() {
        if (this.fielder != null) {
            this.fielderName = this.fielder.getPlayerName();
            this.teamId = this.fielder.getTeamId();
            this.teamName = this.fielder.getTeamName();
        }
    }

    private void validateFieldingScorecard() {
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
            throw new IllegalStateException("Fielding team id is required");
        }

        if (this.teamName == null || this.teamName.isBlank()) {
            throw new IllegalStateException("Fielding team name is required");
        }

        if (this.fielder == null) {
            throw new IllegalStateException("Fielder is required");
        }

        if (this.fielderName == null || this.fielderName.isBlank()) {
            throw new IllegalStateException("Fielder name is required");
        }
    }

    private void validateTeamConsistency() {
        if (!this.match.involvesTeam(this.teamId)) {
            throw new IllegalStateException("Fielding team does not belong to this match");
        }

        if (!this.teamId.equals(this.innings.getBowlingTeamId())) {
            throw new IllegalStateException("Fielder team must match innings bowling team");
        }

        if (!this.teamId.equals(this.fielder.getTeamId())) {
            throw new IllegalStateException("Fielder must belong to fielding team");
        }

        if (!this.fielder.isActive()) {
            throw new IllegalStateException("Fielder must be active match player");
        }
    }

    private void validateStatistics() {
        if (this.catches < 0 || this.runOuts < 0 || this.stumpings < 0 || this.directHits < 0 || this.assistedRunOuts < 0) {

            throw new IllegalStateException("Fielding statistics cannot be negative");
        }
    }

    private void trimTextFields() {
        this.teamName = trim(this.teamName);
        this.fielderName = trim(this.fielderName);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}