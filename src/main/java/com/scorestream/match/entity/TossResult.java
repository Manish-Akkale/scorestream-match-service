package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.TossResultSchema;
import com.scorestream.match.enums.TossDecision;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = TossResultSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = TossResultSchema.UK_MATCH_ID,
                        columnNames = TossResultSchema.COL_MATCH_ID
                ),
                @UniqueConstraint(
                        name = TossResultSchema.UK_EXTERNAL_REF_ID,
                        columnNames = TossResultSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = TossResultSchema.IDX_MATCH,
                        columnList = TossResultSchema.COL_MATCH_ID
                ),
                @Index(
                        name = TossResultSchema.IDX_TOSS_WINNER_TEAM,
                        columnList = TossResultSchema.COL_TOSS_WINNER_TEAM_ID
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
public class TossResult extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = TossResultSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    @Column(
            name = TossResultSchema.COL_TOSS_WINNER_TEAM_ID,
            nullable = false
    )
    private Long tossWinnerTeamId;

    @Column(
            name = TossResultSchema.COL_TOSS_WINNER_TEAM_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String tossWinnerTeamName;

    @Enumerated(EnumType.STRING)
    @Column(
            name = TossResultSchema.COL_DECISION,
            nullable = false,
            length = DbLength.ENUM
    )
    private TossDecision decision;

    @Column(
            name = TossResultSchema.COL_DESCRIPTION,
            length = DbLength.DESCRIPTION
    )
    private String description;

    @Column(
            name = TossResultSchema.COL_EXTERNAL_REF_ID,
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

        validateTossResult();
    }

    @PreUpdate
    private void preUpdate() {
        validateTossResult();
    }

    public void updateTossResult(
            Long tossWinnerTeamId,
            String tossWinnerTeamName,
            TossDecision decision,
            String description
    ) {
        this.tossWinnerTeamId = tossWinnerTeamId;
        this.tossWinnerTeamName = tossWinnerTeamName;
        this.decision = decision;
        this.description = description;
    }

    private void validateTossResult() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required for toss result");
        }

        if (this.tossWinnerTeamId == null) {
            throw new IllegalStateException("Toss winner team id is required");
        }

        if (this.tossWinnerTeamName == null || this.tossWinnerTeamName.isBlank()) {
            throw new IllegalStateException("Toss winner team name is required");
        }

        if (this.decision == null) {
            throw new IllegalStateException("Toss decision is required");
        }

        if (!this.match.involvesTeam(this.tossWinnerTeamId)) {
            throw new IllegalStateException(
                    "Toss winner team does not belong to this match"
            );
        }

        this.tossWinnerTeamName = this.tossWinnerTeamName.trim();

        if (this.description != null) {
            this.description = this.description.trim();
        }
    }
}