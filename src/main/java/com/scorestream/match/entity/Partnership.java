package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.PartnershipSchema;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = PartnershipSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = PartnershipSchema.UK_INNINGS_WICKET,
                        columnNames = {
                                PartnershipSchema.COL_INNINGS_ID,
                                PartnershipSchema.COL_WICKET_NUMBER
                        }
                ),
                @UniqueConstraint(
                        name = PartnershipSchema.UK_EXTERNAL_REF_ID,
                        columnNames = PartnershipSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = PartnershipSchema.IDX_MATCH,
                        columnList = PartnershipSchema.COL_MATCH_ID
                ),
                @Index(
                        name = PartnershipSchema.IDX_INNINGS,
                        columnList = PartnershipSchema.COL_INNINGS_ID
                ),
                @Index(
                        name = PartnershipSchema.IDX_TEAM,
                        columnList = PartnershipSchema.COL_TEAM_ID
                ),
                @Index(
                        name = PartnershipSchema.IDX_BATSMAN_ONE,
                        columnList = PartnershipSchema.COL_BATSMAN_ONE_ID
                ),
                @Index(
                        name = PartnershipSchema.IDX_BATSMAN_TWO,
                        columnList = PartnershipSchema.COL_BATSMAN_TWO_ID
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
public class Partnership extends BaseEntity {

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = PartnershipSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = PartnershipSchema.COL_INNINGS_ID,
            nullable = false
    )
    private Innings innings;

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    @Column(
            name = PartnershipSchema.COL_TEAM_ID,
            nullable = false
    )
    private Long teamId;

    @Column(
            name = PartnershipSchema.COL_TEAM_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String teamName;

    /*
     * =========================================
     * BATSMEN
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = PartnershipSchema.COL_BATSMAN_ONE_ID,
            nullable = false
    )
    private MatchPlayer batsmanOne;

    @Column(
            name = PartnershipSchema.COL_BATSMAN_ONE_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String batsmanOneName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = PartnershipSchema.COL_BATSMAN_TWO_ID,
            nullable = false
    )
    private MatchPlayer batsmanTwo;

    @Column(
            name = PartnershipSchema.COL_BATSMAN_TWO_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String batsmanTwoName;

    /*
     * =========================================
     * PARTNERSHIP INFO
     * =========================================
     */

    @Column(
            name = PartnershipSchema.COL_WICKET_NUMBER,
            nullable = false
    )
    private Integer wicketNumber;

    @Column(
            name = PartnershipSchema.COL_RUNS,
            nullable = false
    )
    private Integer runs;

    @Column(
            name = PartnershipSchema.COL_BALLS,
            nullable = false
    )
    private Integer balls;

    @Column(
            name = PartnershipSchema.COL_BATSMAN_ONE_RUNS,
            nullable = false
    )
    private Integer batsmanOneRuns;

    @Column(
            name = PartnershipSchema.COL_BATSMAN_ONE_BALLS,
            nullable = false
    )
    private Integer batsmanOneBalls;

    @Column(
            name = PartnershipSchema.COL_BATSMAN_TWO_RUNS,
            nullable = false
    )
    private Integer batsmanTwoRuns;

    @Column(
            name = PartnershipSchema.COL_BATSMAN_TWO_BALLS,
            nullable = false
    )
    private Integer batsmanTwoBalls;

    @Column(
            name = PartnershipSchema.COL_START_BALL_SEQUENCE,
            nullable = false
    )
    private Integer startBallSequence;

    @Column(name = PartnershipSchema.COL_END_BALL_SEQUENCE)
    private Integer endBallSequence;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(
            name = PartnershipSchema.COL_IS_UNBROKEN,
            nullable = false
    )
    private boolean unbroken;

    @Column(
            name = PartnershipSchema.COL_IS_ACTIVE,
            nullable = false
    )
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(
            name = PartnershipSchema.COL_EXTERNAL_REF_ID,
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
        populateSnapshots();
        validatePartnership();

        this.active = true;
        this.unbroken = true;
    }

    @PreUpdate
    private void preUpdate() {
        populateSnapshots();
        validatePartnership();
    }

    /*
     * =========================================
     * DOMAIN METHODS
     * =========================================
     */

    public void addRunsForBatsmanOne(
            Integer runs,
            boolean legalBall
    ) {
        validateRuns(runs);

        this.runs += runs;
        this.batsmanOneRuns += runs;

        if (legalBall) {
            this.balls += 1;
            this.batsmanOneBalls += 1;
        }
    }

    public void addRunsForBatsmanTwo(
            Integer runs,
            boolean legalBall
    ) {
        validateRuns(runs);

        this.runs += runs;
        this.batsmanTwoRuns += runs;

        if (legalBall) {
            this.balls += 1;
            this.batsmanTwoBalls += 1;
        }
    }

    public void addExtras(
            Integer runs,
            boolean legalBall
    ) {
        validateRuns(runs);

        this.runs += runs;

        if (legalBall) {
            this.balls += 1;
        }
    }

    public void closePartnership(Integer endBallSequence) {
        if (endBallSequence == null
                || endBallSequence < this.startBallSequence) {

            throw new IllegalArgumentException(
                    "End ball sequence cannot be before start ball sequence"
            );
        }

        this.endBallSequence = endBallSequence;
        this.unbroken = false;
        this.active = false;
    }

    public boolean involvesBatsman(MatchPlayer batsman) {
        return batsman != null
                && (
                batsman.equals(this.batsmanOne)
                        || batsman.equals(this.batsmanTwo)
        );
    }

    public boolean involvesBatsmanId(Long matchPlayerId) {
        return matchPlayerId != null
                && (
                matchPlayerId.equals(this.batsmanOne.getId())
                        || matchPlayerId.equals(this.batsmanTwo.getId())
        );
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

        if (this.balls == null) {
            this.balls = 0;
        }

        if (this.batsmanOneRuns == null) {
            this.batsmanOneRuns = 0;
        }

        if (this.batsmanOneBalls == null) {
            this.batsmanOneBalls = 0;
        }

        if (this.batsmanTwoRuns == null) {
            this.batsmanTwoRuns = 0;
        }

        if (this.batsmanTwoBalls == null) {
            this.batsmanTwoBalls = 0;
        }
    }

    private void populateSnapshots() {
        if (this.batsmanOne != null) {
            this.batsmanOneName = this.batsmanOne.getPlayerName();
        }

        if (this.batsmanTwo != null) {
            this.batsmanTwoName = this.batsmanTwo.getPlayerName();
        }

        if (this.innings != null) {
            this.teamId = this.innings.getBattingTeamId();
            this.teamName = this.innings.getBattingTeamName();
        }
    }

    private void validatePartnership() {
        validateRequiredFields();
        validateBatsmen();
        validateTeamConsistency();
        validateBallSequence();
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
            throw new IllegalStateException("Team id is required");
        }

        if (this.teamName == null || this.teamName.isBlank()) {
            throw new IllegalStateException("Team name is required");
        }

        if (this.batsmanOne == null) {
            throw new IllegalStateException("Batsman one is required");
        }

        if (this.batsmanOneName == null || this.batsmanOneName.isBlank()) {
            throw new IllegalStateException("Batsman one name is required");
        }

        if (this.batsmanTwo == null) {
            throw new IllegalStateException("Batsman two is required");
        }

        if (this.batsmanTwoName == null || this.batsmanTwoName.isBlank()) {
            throw new IllegalStateException("Batsman two name is required");
        }

        if (this.wicketNumber == null) {
            throw new IllegalStateException("Wicket number is required");
        }

        if (this.startBallSequence == null) {
            throw new IllegalStateException("Start ball sequence is required");
        }
    }

    private void validateBatsmen() {
        if (this.batsmanOne.equals(this.batsmanTwo)) {
            throw new IllegalStateException(
                    "Both batsmen in partnership cannot be same"
            );
        }

        if (!this.batsmanOne.getTeamId().equals(this.teamId)
                || !this.batsmanTwo.getTeamId().equals(this.teamId)) {

            throw new IllegalStateException(
                    "Both batsmen must belong to partnership team"
            );
        }

        if (!this.batsmanOne.isActive()
                || !this.batsmanTwo.isActive()) {

            throw new IllegalStateException(
                    "Both batsmen must be active match players"
            );
        }
    }

    private void validateTeamConsistency() {
        if (!this.teamId.equals(this.innings.getBattingTeamId())) {
            throw new IllegalStateException(
                    "Partnership team must be innings batting team"
            );
        }

        if (!this.match.involvesTeam(this.teamId)) {
            throw new IllegalStateException(
                    "Partnership team does not belong to this match"
            );
        }
    }

    private void validateBallSequence() {
        if (this.wicketNumber < 0 || this.wicketNumber > 10) {
            throw new IllegalStateException(
                    "Wicket number must be between 0 and 10"
            );
        }

        if (this.startBallSequence < 1) {
            throw new IllegalStateException(
                    "Start ball sequence must be positive"
            );
        }

        if (this.endBallSequence != null
                && this.endBallSequence < this.startBallSequence) {

            throw new IllegalStateException(
                    "End ball sequence cannot be before start ball sequence"
            );
        }
    }

    private void validateStatistics() {
        if (this.runs < 0
                || this.balls < 0
                || this.batsmanOneRuns < 0
                || this.batsmanOneBalls < 0
                || this.batsmanTwoRuns < 0
                || this.batsmanTwoBalls < 0) {

            throw new IllegalStateException(
                    "Partnership statistics cannot be negative"
            );
        }

        if (this.batsmanOneBalls + this.batsmanTwoBalls > this.balls) {
            throw new IllegalStateException(
                    "Batsman balls cannot exceed partnership balls"
            );
        }

        if (this.batsmanOneRuns + this.batsmanTwoRuns > this.runs) {
            throw new IllegalStateException(
                    "Batsman runs cannot exceed partnership runs"
            );
        }
    }

    private void validateRuns(Integer runs) {
        if (runs == null || runs < 0) {
            throw new IllegalArgumentException(
                    "Runs cannot be negative"
            );
        }
    }

    private void trimTextFields() {
        this.teamName = trim(this.teamName);
        this.batsmanOneName = trim(this.batsmanOneName);
        this.batsmanTwoName = trim(this.batsmanTwoName);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}