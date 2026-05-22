package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.MatchTimelineSchema;
import com.scorestream.match.enums.TimelineEventType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = MatchTimelineSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = MatchTimelineSchema.UK_EXTERNAL_REF_ID,
                        columnNames = MatchTimelineSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = MatchTimelineSchema.IDX_MATCH,
                        columnList = MatchTimelineSchema.COL_MATCH_ID
                ),
                @Index(
                        name = MatchTimelineSchema.IDX_INNINGS,
                        columnList = MatchTimelineSchema.COL_INNINGS_ID
                ),
                @Index(
                        name = MatchTimelineSchema.IDX_EVENT_TYPE,
                        columnList = MatchTimelineSchema.COL_EVENT_TYPE
                ),
                @Index(
                        name = MatchTimelineSchema.IDX_BALL_SEQUENCE,
                        columnList = MatchTimelineSchema.COL_BALL_SEQUENCE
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
public class MatchTimeline extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = MatchTimelineSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = MatchTimelineSchema.COL_INNINGS_ID)
    private Innings innings;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = MatchTimelineSchema.COL_BALL_EVENT_ID)
    private BallEvent ballEvent;

    @Enumerated(EnumType.STRING)
    @Column(
            name = MatchTimelineSchema.COL_EVENT_TYPE,
            nullable = false,
            length = DbLength.ENUM
    )
    private TimelineEventType eventType;

    @Column(
            name = MatchTimelineSchema.COL_TITLE,
            nullable = false,
            length = DbLength.NAME
    )
    private String title;

    @Column(
            name = MatchTimelineSchema.COL_DESCRIPTION,
            length = DbLength.DESCRIPTION
    )
    private String description;

    @Column(
            name = MatchTimelineSchema.COL_OVER_TEXT,
            length = DbLength.SHORT_NAME
    )
    private String overText;

    @Column(name = MatchTimelineSchema.COL_BALL_SEQUENCE)
    private Integer ballSequence;

    @Column(name = MatchTimelineSchema.COL_DISPLAY_ORDER)
    private Integer displayOrder;

    @Column(
            name = MatchTimelineSchema.COL_IS_KEY_EVENT,
            nullable = false
    )
    private boolean keyEvent;

    @Column(
            name = MatchTimelineSchema.COL_IS_ACTIVE,
            nullable = false
    )
    private boolean active;

    @Column(
            name = MatchTimelineSchema.COL_EXTERNAL_REF_ID,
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

        if (this.eventType == null) {
            this.eventType = TimelineEventType.GENERAL;
        }

        if (this.ballEvent != null) {
            this.ballSequence = this.ballEvent.getBallSequence();
        }

        validateMatchTimeline();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        validateMatchTimeline();
    }

    public void updateTimeline(
            TimelineEventType eventType,
            String title,
            String description
    ) {
        this.eventType = eventType;
        this.title = title;
        this.description = description;
    }

    public void updateDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public void markAsKeyEvent() {
        this.keyEvent = true;
    }

    public void removeKeyEvent() {
        this.keyEvent = false;
    }

    public void deactivate() {
        this.active = false;
    }

    private void validateMatchTimeline() {

        if (this.eventType == null) {
            throw new IllegalStateException(
                    "Timeline event type is required"
            );
        }

        if (this.title == null || this.title.isBlank()) {
            throw new IllegalStateException(
                    "Timeline title is required"
            );
        }

        this.title = this.title.trim();

        if (ballSequence != null && ballSequence < 1) {
            throw new IllegalStateException(
                    "Ball sequence must be positive"
            );
        }

        if (displayOrder != null && displayOrder < 1) {
            throw new IllegalStateException(
                    "Display order must be positive"
            );
        }

        if (innings != null
                && match != null
                && !match.equals(innings.getMatch())) {

            throw new IllegalStateException(
                    "Timeline innings must belong to match"
            );
        }
    }
}