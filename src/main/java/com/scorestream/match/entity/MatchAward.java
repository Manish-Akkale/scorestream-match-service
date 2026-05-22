package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.MatchAwardSchema;
import com.scorestream.match.enums.MatchAwardType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = MatchAwardSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = MatchAwardSchema.UK_MATCH_AWARD_TYPE,
                        columnNames = {
                                MatchAwardSchema.COL_MATCH_ID,
                                MatchAwardSchema.COL_AWARD_TYPE
                        }
                ),
                @UniqueConstraint(
                        name = MatchAwardSchema.UK_EXTERNAL_REF_ID,
                        columnNames = MatchAwardSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = MatchAwardSchema.IDX_MATCH,
                        columnList = MatchAwardSchema.COL_MATCH_ID
                ),
                @Index(
                        name = MatchAwardSchema.IDX_TEAM,
                        columnList = MatchAwardSchema.COL_TEAM_ID
                ),
                @Index(
                        name = MatchAwardSchema.IDX_PLAYER,
                        columnList = MatchAwardSchema.COL_PLAYER_ID
                ),
                @Index(
                        name = MatchAwardSchema.IDX_AWARD_TYPE,
                        columnList = MatchAwardSchema.COL_AWARD_TYPE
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
public class MatchAward extends BaseEntity {

    /*
     * =========================================
     * MATCH
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = MatchAwardSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    @Column(name = MatchAwardSchema.COL_TEAM_ID)
    private Long teamId;

    @Column(
            name = MatchAwardSchema.COL_TEAM_NAME,
            length = DbLength.NAME
    )
    private String teamName;

    /*
     * =========================================
     * PLAYER SNAPSHOT
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = MatchAwardSchema.COL_MATCH_PLAYER_ID)
    private MatchPlayer matchPlayer;

    @Column(name = MatchAwardSchema.COL_PLAYER_ID)
    private Long playerId;

    @Column(
            name = MatchAwardSchema.COL_PLAYER_NAME,
            length = DbLength.NAME
    )
    private String playerName;

    /*
     * =========================================
     * AWARD DETAILS
     * =========================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = MatchAwardSchema.COL_AWARD_TYPE,
            nullable = false,
            length = DbLength.ENUM
    )
    private MatchAwardType awardType;

    @Column(
            name = MatchAwardSchema.COL_TITLE,
            nullable = false,
            length = DbLength.NAME
    )
    private String title;

    @Column(
            name = MatchAwardSchema.COL_DESCRIPTION,
            length = DbLength.DESCRIPTION
    )
    private String description;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(
            name = MatchAwardSchema.COL_IS_ACTIVE,
            nullable = false
    )
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(
            name = MatchAwardSchema.COL_EXTERNAL_REF_ID,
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

        populatePlayerSnapshot();
        validateMatchAward();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        populatePlayerSnapshot();
        validateMatchAward();
    }

    /*
     * =========================================
     * DOMAIN METHODS
     * =========================================
     */

    public void updateAward(
            MatchAwardType awardType,
            String title,
            String description
    ) {
        this.awardType = awardType;
        this.title = title;
        this.description = description;
    }

    public void assignPlayer(MatchPlayer matchPlayer) {
        this.matchPlayer = matchPlayer;
        populatePlayerSnapshot();
    }

    public void clearPlayer() {
        this.matchPlayer = null;
        this.playerId = null;
        this.playerName = null;
        this.teamId = null;
        this.teamName = null;
    }

    public void deactivate() {
        this.active = false;
    }

    public void activate() {
        this.active = true;
    }

    /*
     * =========================================
     * PRIVATE HELPERS
     * =========================================
     */

    private void populatePlayerSnapshot() {
        if (this.matchPlayer == null) {
            return;
        }

        this.playerId = this.matchPlayer.getPlayerId();
        this.playerName = this.matchPlayer.getPlayerName();
        this.teamId = this.matchPlayer.getTeamId();
        this.teamName = this.matchPlayer.getTeamName();
    }

    private void validateMatchAward() {
        validateRequiredFields();
        validatePlayer();
        trimTextFields();
    }

    private void validateRequiredFields() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.awardType == null) {
            throw new IllegalStateException("Award type is required");
        }

        if (this.title == null || this.title.isBlank()) {
            throw new IllegalStateException("Award title is required");
        }
    }

    private void validatePlayer() {
        if (this.matchPlayer == null) {
            return;
        }

        if (!this.matchPlayer.getMatch().getId().equals(this.match.getId())) {
            throw new IllegalStateException("Award player must belong to this match");
        }

        if (this.teamId != null && !this.match.involvesTeam(this.teamId)) {
            throw new IllegalStateException("Award player team must belong to match");
        }

        if (!this.matchPlayer.isActive()) {
            throw new IllegalStateException("Award player must be active");
        }
    }

    private void trimTextFields() {
        this.teamName = trim(this.teamName);
        this.playerName = trim(this.playerName);
        this.title = trim(this.title);
        this.description = trim(this.description);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}