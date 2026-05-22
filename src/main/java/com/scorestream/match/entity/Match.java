package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.MatchSchema;
import com.scorestream.match.enums.MatchStatus;
import com.scorestream.match.enums.TossDecision;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = MatchSchema.TABLE_NAME, uniqueConstraints = {@UniqueConstraint(name = MatchSchema.UK_EXTERNAL_REF_ID, columnNames = MatchSchema.COL_EXTERNAL_REF_ID)}, indexes = {@Index(name = MatchSchema.IDX_SERIES, columnList = MatchSchema.COL_SERIES_ID), @Index(name = MatchSchema.IDX_VENUE, columnList = MatchSchema.COL_VENUE_ID), @Index(name = MatchSchema.IDX_HOME_TEAM, columnList = MatchSchema.COL_HOME_TEAM_ID), @Index(name = MatchSchema.IDX_AWAY_TEAM, columnList = MatchSchema.COL_AWAY_TEAM_ID), @Index(name = MatchSchema.IDX_STATUS, columnList = MatchSchema.COL_STATUS), @Index(name = MatchSchema.IDX_START_TIME, columnList = MatchSchema.COL_START_TIME)})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class Match extends BaseEntity {

    /*
     * =========================================
     * EXTERNAL SERVICE SNAPSHOTS
     * =========================================
     */

    @Column(name = MatchSchema.COL_SERIES_ID, nullable = false)
    private Long seriesId;

    @Column(name = MatchSchema.COL_SERIES_NAME, nullable = false, length = DbLength.NAME)
    private String seriesName;

    @Column(name = MatchSchema.COL_VENUE_ID, nullable = false)
    private Long venueId;

    @Column(name = MatchSchema.COL_VENUE_NAME, nullable = false, length = DbLength.NAME)
    private String venueName;

    @Column(name = MatchSchema.COL_HOME_TEAM_ID, nullable = false)
    private Long homeTeamId;

    @Column(name = MatchSchema.COL_HOME_TEAM_NAME, nullable = false, length = DbLength.NAME)
    private String homeTeamName;

    @Column(name = MatchSchema.COL_AWAY_TEAM_ID, nullable = false)
    private Long awayTeamId;

    @Column(name = MatchSchema.COL_AWAY_TEAM_NAME, nullable = false, length = DbLength.NAME)
    private String awayTeamName;

    /*
     * =========================================
     * MATCH INFORMATION
     * =========================================
     */

    @Column(name = MatchSchema.COL_MATCH_NUMBER)
    private Integer matchNumber;

    @Column(name = MatchSchema.COL_TITLE, nullable = false, length = DbLength.NAME)
    private String title;

    @Column(name = MatchSchema.COL_START_TIME, nullable = false)
    private LocalDateTime startTime;

    @Enumerated(EnumType.STRING)
    @Column(name = MatchSchema.COL_STATUS, nullable = false, length = DbLength.ENUM)
    private MatchStatus status;

    /*
     * =========================================
     * TOSS SNAPSHOT
     * =========================================
     */

    @Column(name = MatchSchema.COL_TOSS_WINNER_TEAM_ID)
    private Long tossWinnerTeamId;

    @Column(name = MatchSchema.COL_TOSS_WINNER_TEAM_NAME, length = DbLength.NAME)
    private String tossWinnerTeamName;

    @Enumerated(EnumType.STRING)
    @Column(name = MatchSchema.COL_TOSS_DECISION, length = DbLength.ENUM)
    private TossDecision tossDecision;

    /*
     * =========================================
     * RESULT SNAPSHOT
     * =========================================
     */

    @Column(name = MatchSchema.COL_WINNER_TEAM_ID)
    private Long winnerTeamId;

    @Column(name = MatchSchema.COL_WINNER_TEAM_NAME, length = DbLength.NAME)
    private String winnerTeamName;

    @Column(name = MatchSchema.COL_RESULT_TEXT, length = DbLength.DESCRIPTION)
    private String resultText;


    /*
     * =========================================
     * EXTERNAL REFERENCE
     * =========================================
     */

    @Column(name = MatchSchema.COL_EXTERNAL_REF_ID, nullable = false, unique = true, updatable = false)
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

        if (this.status == null) {
            this.status = MatchStatus.SCHEDULED;
        }

        validateMatch();
    }

    @PreUpdate
    private void preUpdate() {
        validateMatch();
    }

    /*
     * =========================================
     * DOMAIN METHODS
     * =========================================
     */

    public void updateBasicInformation(Integer matchNumber, String title, LocalDateTime startTime) {
        this.matchNumber = matchNumber;
        this.title = title;
        this.startTime = startTime;
    }

    public void updateSeriesSnapshot(Long seriesId, String seriesName) {
        this.seriesId = seriesId;
        this.seriesName = seriesName;
    }

    public void updateVenueSnapshot(Long venueId, String venueName) {
        this.venueId = venueId;
        this.venueName = venueName;
    }

    public void updateTeamsSnapshot(Long homeTeamId, String homeTeamName, Long awayTeamId, String awayTeamName) {
        this.homeTeamId = homeTeamId;
        this.homeTeamName = homeTeamName;
        this.awayTeamId = awayTeamId;
        this.awayTeamName = awayTeamName;
    }

    public void updateSchedule(Long venueId, String venueName, LocalDateTime startTime) {
        this.venueId = venueId;
        this.venueName = venueName;
        this.startTime = startTime;
    }

    public void updateStatus(MatchStatus newStatus) {
        validateStatusTransition(this.status, newStatus);
        this.status = newStatus;
    }

    public void updateToss(Long tossWinnerTeamId, String tossWinnerTeamName, TossDecision tossDecision) {
        validateTeamBelongsToMatch(tossWinnerTeamId);

        this.tossWinnerTeamId = tossWinnerTeamId;
        this.tossWinnerTeamName = tossWinnerTeamName;
        this.tossDecision = tossDecision;
    }

    public void completeMatch(Long winnerTeamId, String winnerTeamName, String resultText) {
        if (winnerTeamId != null) {
            validateTeamBelongsToMatch(winnerTeamId);
        }

        this.winnerTeamId = winnerTeamId;
        this.winnerTeamName = winnerTeamName;
        this.resultText = resultText;
        this.status = MatchStatus.COMPLETED;
    }

    public void abandonMatch(String resultText) {
        this.resultText = resultText;
        this.status = MatchStatus.ABANDONED;
    }

    public void cancelMatch(String resultText) {
        this.resultText = resultText;
        this.status = MatchStatus.CANCELLED;
    }


    /*
     * =========================================
     * DOMAIN HELPERS
     * =========================================
     */

    public boolean isLive() {
        return this.status == MatchStatus.LIVE;
    }

    public boolean isCompleted() {
        return this.status == MatchStatus.COMPLETED;
    }

    public boolean involvesTeam(Long teamId) {
        return teamId != null && (teamId.equals(this.homeTeamId) || teamId.equals(this.awayTeamId));
    }

    /*
     * =========================================
     * VALIDATION
     * =========================================
     */

    private void validateMatch() {
        validateRequiredFields();
        validateTeams();
        trimTextFields();
    }

    private void validateRequiredFields() {
        if (this.seriesId == null) {
            throw new IllegalStateException("Series id is required");
        }

        if (this.seriesName == null || this.seriesName.isBlank()) {
            throw new IllegalStateException("Series name is required");
        }

        if (this.venueId == null) {
            throw new IllegalStateException("Venue id is required");
        }

        if (this.venueName == null || this.venueName.isBlank()) {
            throw new IllegalStateException("Venue name is required");
        }

        if (this.homeTeamId == null) {
            throw new IllegalStateException("Home team id is required");
        }

        if (this.homeTeamName == null || this.homeTeamName.isBlank()) {
            throw new IllegalStateException("Home team name is required");
        }

        if (this.awayTeamId == null) {
            throw new IllegalStateException("Away team id is required");
        }

        if (this.awayTeamName == null || this.awayTeamName.isBlank()) {
            throw new IllegalStateException("Away team name is required");
        }

        if (this.title == null || this.title.isBlank()) {
            throw new IllegalStateException("Match title is required");
        }

        if (this.startTime == null) {
            throw new IllegalStateException("Match start time is required");
        }
    }

    private void validateTeams() {
        if (this.homeTeamId != null && this.homeTeamId.equals(this.awayTeamId)) {

            throw new IllegalStateException("Home team and away team cannot be same");
        }
    }

    private void validateTeamBelongsToMatch(Long teamId) {
        if (!involvesTeam(teamId)) {
            throw new IllegalStateException("Team does not belong to this match");
        }
    }

    private void validateStatusTransition(MatchStatus currentStatus, MatchStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalStateException("New match status is required");
        }

        if (currentStatus == MatchStatus.COMPLETED) {
            throw new IllegalStateException("Completed match status cannot be changed");
        }

        if (currentStatus == MatchStatus.CANCELLED) {
            throw new IllegalStateException("Cancelled match status cannot be changed");
        }
    }

    private void trimTextFields() {
        this.seriesName = trim(this.seriesName);
        this.venueName = trim(this.venueName);
        this.homeTeamName = trim(this.homeTeamName);
        this.awayTeamName = trim(this.awayTeamName);
        this.tossWinnerTeamName = trim(this.tossWinnerTeamName);
        this.winnerTeamName = trim(this.winnerTeamName);
        this.title = trim(this.title);
        this.resultText = trim(this.resultText);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}