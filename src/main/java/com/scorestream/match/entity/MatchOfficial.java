package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.MatchOfficialSchema;
import com.scorestream.match.enums.MatchOfficialRole;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = MatchOfficialSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = MatchOfficialSchema.UK_MATCH_OFFICIAL_ROLE,
                        columnNames = {
                                MatchOfficialSchema.COL_MATCH_ID,
                                MatchOfficialSchema.COL_OFFICIAL_ID,
                                MatchOfficialSchema.COL_ROLE
                        }
                ),
                @UniqueConstraint(
                        name = MatchOfficialSchema.UK_EXTERNAL_REF_ID,
                        columnNames = MatchOfficialSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = MatchOfficialSchema.IDX_MATCH,
                        columnList = MatchOfficialSchema.COL_MATCH_ID
                ),
                @Index(
                        name = MatchOfficialSchema.IDX_OFFICIAL,
                        columnList = MatchOfficialSchema.COL_OFFICIAL_ID
                ),
                @Index(
                        name = MatchOfficialSchema.IDX_ROLE,
                        columnList = MatchOfficialSchema.COL_ROLE
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class MatchOfficial extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = MatchOfficialSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    @Column(
            name = MatchOfficialSchema.COL_OFFICIAL_ID,
            nullable = false
    )
    private Long officialId;

    @Column(
            name = MatchOfficialSchema.COL_OFFICIAL_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String officialName;

    @Enumerated(EnumType.STRING)
    @Column(
            name = MatchOfficialSchema.COL_ROLE,
            nullable = false,
            length = DbLength.ENUM
    )
    private MatchOfficialRole role;

    @Column(name = MatchOfficialSchema.COL_DISPLAY_ORDER)
    private Integer displayOrder;

    @Column(
            name = MatchOfficialSchema.COL_IS_ACTIVE,
            nullable = false
    )
    private boolean active;

    @Column(
            name = MatchOfficialSchema.COL_EXTERNAL_REF_ID,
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

        validateMatchOfficial();
        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        validateMatchOfficial();
    }

    public void updateOfficialSnapshot(
            Long officialId,
            String officialName
    ) {
        this.officialId = officialId;
        this.officialName = officialName;
    }

    public void updateRole(MatchOfficialRole role) {
        this.role = role;
    }

    public void updateDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    private void validateMatchOfficial() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.officialId == null) {
            throw new IllegalStateException("Official id is required");
        }

        if (this.officialName == null || this.officialName.isBlank()) {
            throw new IllegalStateException("Official name is required");
        }

        if (this.role == null) {
            throw new IllegalStateException("Official role is required");
        }

        if (this.displayOrder != null && this.displayOrder < 0) {
            throw new IllegalStateException("Display order cannot be negative");
        }

        this.officialName = this.officialName.trim();
    }
}