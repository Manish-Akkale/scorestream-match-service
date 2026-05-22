package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.MatchResultSchema;
import com.scorestream.match.enums.ResultType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = MatchResultSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = MatchResultSchema.UK_MATCH_ID,
                        columnNames = MatchResultSchema.COL_MATCH_ID
                ),
                @UniqueConstraint(
                        name = MatchResultSchema.UK_EXTERNAL_REF_ID,
                        columnNames = MatchResultSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = MatchResultSchema.IDX_MATCH,
                        columnList = MatchResultSchema.COL_MATCH_ID
                ),
                @Index(
                        name = MatchResultSchema.IDX_WINNER_TEAM,
                        columnList = MatchResultSchema.COL_WINNER_TEAM_ID
                ),
                @Index(
                        name = MatchResultSchema.IDX_RESULT_TYPE,
                        columnList = MatchResultSchema.COL_RESULT_TYPE
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class MatchResult extends BaseEntity {

    /*
     * =========================================
     * MATCH
     * =========================================
     */

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = MatchResultSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    /*
     * =========================================
     * TEAM SNAPSHOTS
     * =========================================
     */

    @Column(name = MatchResultSchema.COL_WINNER_TEAM_ID)
    private Long winnerTeamId;

    @Column(name = MatchResultSchema.COL_WINNER_TEAM_NAME, length = DbLength.NAME)
    private String winnerTeamName;

    @Column(name = MatchResultSchema.COL_LOSER_TEAM_ID)
    private Long loserTeamId;

    @Column(name = MatchResultSchema.COL_LOSER_TEAM_NAME, length = DbLength.NAME)
    private String loserTeamName;

    /*
     * =========================================
     * RESULT
     * =========================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = MatchResultSchema.COL_RESULT_TYPE,
            nullable = false,
            length = DbLength.ENUM
    )
    private ResultType resultType;

    @Column(name = MatchResultSchema.COL_WIN_MARGIN_RUNS)
    private Integer winMarginRuns;

    @Column(name = MatchResultSchema.COL_WIN_MARGIN_WICKETS)
    private Integer winMarginWickets;

    @Column(name = MatchResultSchema.COL_RESULT_TEXT, length = DbLength.DESCRIPTION)
    private String resultText;

    @Column(name = MatchResultSchema.COL_SHORT_RESULT_TEXT, length = DbLength.DESCRIPTION)
    private String shortResultText;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(name = MatchResultSchema.COL_IS_ACTIVE, nullable = false)
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(
            name = MatchResultSchema.COL_EXTERNAL_REF_ID,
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

        validateMatchResult();
        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        validateMatchResult();
    }

    public void updateResult(
            Long winnerTeamId,
            String winnerTeamName,
            Long loserTeamId,
            String loserTeamName,
            ResultType resultType,
            Integer winMarginRuns,
            Integer winMarginWickets,
            String resultText,
            String shortResultText
    ) {
        this.winnerTeamId = winnerTeamId;
        this.winnerTeamName = winnerTeamName;
        this.loserTeamId = loserTeamId;
        this.loserTeamName = loserTeamName;
        this.resultType = resultType;
        this.winMarginRuns = winMarginRuns;
        this.winMarginWickets = winMarginWickets;
        this.resultText = resultText;
        this.shortResultText = shortResultText;
    }

    private void validateMatchResult() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.resultType == null) {
            throw new IllegalStateException("Result type is required");
        }

        validateTeams();
        validateMargins();
        trimTextFields();
    }

    private void validateTeams() {
        if (this.winnerTeamId != null && !this.match.involvesTeam(this.winnerTeamId)) {
            throw new IllegalStateException("Winner team does not belong to this match");
        }

        if (this.loserTeamId != null && !this.match.involvesTeam(this.loserTeamId)) {
            throw new IllegalStateException("Loser team does not belong to this match");
        }

        if (this.winnerTeamId != null
                && this.loserTeamId != null
                && this.winnerTeamId.equals(this.loserTeamId)) {
            throw new IllegalStateException("Winner and loser team cannot be same");
        }
    }

    private void validateMargins() {
        if (this.winMarginRuns != null && this.winMarginRuns < 0) {
            throw new IllegalStateException("Win margin runs cannot be negative");
        }

        if (this.winMarginWickets != null
                && (this.winMarginWickets < 0 || this.winMarginWickets > 10)) {
            throw new IllegalStateException("Win margin wickets must be between 0 and 10");
        }
    }

    private void trimTextFields() {
        this.winnerTeamName = trim(this.winnerTeamName);
        this.loserTeamName = trim(this.loserTeamName);
        this.resultText = trim(this.resultText);
        this.shortResultText = trim(this.shortResultText);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}