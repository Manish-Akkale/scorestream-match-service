package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.MatchPlayerSchema;
import com.scorestream.match.enums.MatchPlayerRole;
import com.scorestream.match.enums.MatchPlayerStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = MatchPlayerSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = MatchPlayerSchema.UK_MATCH_PLAYER,
                        columnNames = {
                                MatchPlayerSchema.COL_MATCH_ID,
                                MatchPlayerSchema.COL_PLAYER_ID
                        }
                ),
                @UniqueConstraint(
                        name = MatchPlayerSchema.UK_EXTERNAL_REF_ID,
                        columnNames = MatchPlayerSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = MatchPlayerSchema.IDX_MATCH,
                        columnList = MatchPlayerSchema.COL_MATCH_ID
                ),
                @Index(
                        name = MatchPlayerSchema.IDX_TEAM,
                        columnList = MatchPlayerSchema.COL_TEAM_ID
                ),
                @Index(
                        name = MatchPlayerSchema.IDX_PLAYER,
                        columnList = MatchPlayerSchema.COL_PLAYER_ID
                ),
                @Index(
                        name = MatchPlayerSchema.IDX_STATUS,
                        columnList = MatchPlayerSchema.COL_STATUS
                ),
                @Index(
                        name = MatchPlayerSchema.IDX_PLAYING_XI,
                        columnList = MatchPlayerSchema.COL_IS_PLAYING_XI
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
public class MatchPlayer extends BaseEntity {

    /*
     * =========================================
     * MATCH
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = MatchPlayerSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    @Column(
            name = MatchPlayerSchema.COL_TEAM_ID,
            nullable = false
    )
    private Long teamId;

    @Column(
            name = MatchPlayerSchema.COL_TEAM_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String teamName;

    /*
     * =========================================
     * PLAYER SNAPSHOT
     * =========================================
     */

    @Column(
            name = MatchPlayerSchema.COL_PLAYER_ID,
            nullable = false
    )
    private Long playerId;

    @Column(
            name = MatchPlayerSchema.COL_PLAYER_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String playerName;

    /*
     * =========================================
     * ROLE / STATUS
     * =========================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = MatchPlayerSchema.COL_ROLE,
            nullable = false,
            length = DbLength.ENUM
    )
    private MatchPlayerRole role;

    @Enumerated(EnumType.STRING)
    @Column(
            name = MatchPlayerSchema.COL_STATUS,
            nullable = false,
            length = DbLength.ENUM
    )
    private MatchPlayerStatus status;

    /*
     * =========================================
     * ORDERING
     * =========================================
     */

    @Column(name = MatchPlayerSchema.COL_BATTING_POSITION)
    private Integer battingPosition;

    @Column(name = MatchPlayerSchema.COL_BOWLING_POSITION)
    private Integer bowlingPosition;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(name = MatchPlayerSchema.COL_IS_PLAYING_XI, nullable = false)
    private boolean playingXi;

    @Column(name = MatchPlayerSchema.COL_IS_SUBSTITUTE, nullable = false)
    private boolean substitute;

    @Column(name = MatchPlayerSchema.COL_IS_CAPTAIN, nullable = false)
    private boolean captain;

    @Column(name = MatchPlayerSchema.COL_IS_VICE_CAPTAIN, nullable = false)
    private boolean viceCaptain;

    @Column(name = MatchPlayerSchema.COL_IS_WICKET_KEEPER, nullable = false)
    private boolean wicketKeeper;

    @Column(name = MatchPlayerSchema.COL_IS_ACTIVE, nullable = false)
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REFERENCES
     * =========================================
     */

    @Column(
            name = MatchPlayerSchema.COL_EXTERNAL_REF_ID,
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

        if (this.role == null) {
            this.role = MatchPlayerRole.PLAYER;
        }

        if (this.status == null) {
            this.status = MatchPlayerStatus.SELECTED;
        }

        validateMatchPlayer();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        validateMatchPlayer();
    }

    /*
     * =========================================
     * DOMAIN METHODS
     * =========================================
     */

    public void updateTeamSnapshot(
            Long teamId,
            String teamName
    ) {
        this.teamId = teamId;
        this.teamName = teamName;
    }

    public void updatePlayerSnapshot(
            Long playerId,
            String playerName
    ) {
        this.playerId = playerId;
        this.playerName = playerName;
    }

    public void markAsPlayingXi() {
        this.playingXi = true;
        this.substitute = false;
        this.status = MatchPlayerStatus.PLAYING_XI;
    }

    public void markAsSubstitute() {
        this.substitute = true;
        this.playingXi = false;
        this.status = MatchPlayerStatus.SUBSTITUTE;
    }

    public void markAsBenched() {
        this.playingXi = false;
        this.substitute = false;
        this.status = MatchPlayerStatus.BENCHED;
    }

    public void markCaptain() {
        this.captain = true;
        this.viceCaptain = false;
        this.role = MatchPlayerRole.CAPTAIN;
    }

    public void removeCaptain() {
        this.captain = false;

        if (this.role == MatchPlayerRole.CAPTAIN) {
            this.role = MatchPlayerRole.PLAYER;
        }
    }

    public void markViceCaptain() {
        this.viceCaptain = true;
        this.captain = false;
        this.role = MatchPlayerRole.VICE_CAPTAIN;
    }

    public void removeViceCaptain() {
        this.viceCaptain = false;

        if (this.role == MatchPlayerRole.VICE_CAPTAIN) {
            this.role = MatchPlayerRole.PLAYER;
        }
    }

    public void markWicketKeeper() {
        this.wicketKeeper = true;
        this.role = MatchPlayerRole.WICKET_KEEPER;
    }

    public void removeWicketKeeper() {
        this.wicketKeeper = false;

        if (this.role == MatchPlayerRole.WICKET_KEEPER) {
            this.role = MatchPlayerRole.PLAYER;
        }
    }

    public void updateBattingPosition(Integer battingPosition) {
        this.battingPosition = battingPosition;
    }

    public void updateBowlingPosition(Integer bowlingPosition) {
        this.bowlingPosition = bowlingPosition;
    }

    public void removeFromMatch() {
        this.status = MatchPlayerStatus.REMOVED;
        this.active = false;
        this.playingXi = false;
        this.substitute = false;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    /*
     * =========================================
     * VALIDATION
     * =========================================
     */

    private void validateMatchPlayer() {
        validateRequiredFields();
        validateTeamBelongsToMatch();
        validateFlags();
        validatePositions();
        trimTextFields();
    }

    private void validateRequiredFields() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.teamId == null) {
            throw new IllegalStateException("Team id is required");
        }

        if (this.teamName == null || this.teamName.isBlank()) {
            throw new IllegalStateException("Team name is required");
        }

        if (this.playerId == null) {
            throw new IllegalStateException("Player id is required");
        }

        if (this.playerName == null || this.playerName.isBlank()) {
            throw new IllegalStateException("Player name is required");
        }

        if (this.role == null) {
            throw new IllegalStateException("Match player role is required");
        }

        if (this.status == null) {
            throw new IllegalStateException("Match player status is required");
        }
    }

    private void validateTeamBelongsToMatch() {
        if (this.match != null
                && this.teamId != null
                && !this.match.involvesTeam(this.teamId)) {

            throw new IllegalStateException(
                    "Player team does not belong to this match"
            );
        }
    }

    private void validateFlags() {
        if (this.playingXi && this.substitute) {
            throw new IllegalStateException(
                    "Player cannot be both playing XI and substitute"
            );
        }

        if (this.captain && this.viceCaptain) {
            throw new IllegalStateException(
                    "Player cannot be both captain and vice captain"
            );
        }
    }

    private void validatePositions() {
        if (this.battingPosition != null
                && (this.battingPosition < 1 || this.battingPosition > 11)) {

            throw new IllegalStateException(
                    "Batting position must be between 1 and 11"
            );
        }

        if (this.bowlingPosition != null
                && this.bowlingPosition < 1) {

            throw new IllegalStateException(
                    "Bowling position must be positive"
            );
        }
    }

    private void trimTextFields() {
        this.teamName = trim(this.teamName);
        this.playerName = trim(this.playerName);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}