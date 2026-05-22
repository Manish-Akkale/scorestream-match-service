package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.CommentaryEventSchema;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(name = CommentaryEventSchema.TABLE_NAME, uniqueConstraints = {@UniqueConstraint(name = CommentaryEventSchema.UK_EXTERNAL_REF_ID, columnNames = CommentaryEventSchema.COL_EXTERNAL_REF_ID)}, indexes = {@Index(name = CommentaryEventSchema.IDX_MATCH, columnList = CommentaryEventSchema.COL_MATCH_ID), @Index(name = CommentaryEventSchema.IDX_INNINGS, columnList = CommentaryEventSchema.COL_INNINGS_ID), @Index(name = CommentaryEventSchema.IDX_BALL_EVENT, columnList = CommentaryEventSchema.COL_BALL_EVENT_ID), @Index(name = CommentaryEventSchema.IDX_BALL_SEQUENCE, columnList = CommentaryEventSchema.COL_BALL_SEQUENCE)})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class CommentaryEvent extends BaseEntity {

    /*
     * =========================================
     * MATCH / INNINGS / BALL
     * =========================================
     */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = CommentaryEventSchema.COL_MATCH_ID, nullable = false)
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = CommentaryEventSchema.COL_INNINGS_ID)
    private Innings innings;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = CommentaryEventSchema.COL_BALL_EVENT_ID)
    private BallEvent ballEvent;

    /*
     * =========================================
     * BALL SNAPSHOT
     * =========================================
     */

    @Column(name = CommentaryEventSchema.COL_OVER_NUMBER)
    private Integer overNumber;

    @Column(name = CommentaryEventSchema.COL_BALL_NUMBER)
    private Integer ballNumber;

    @Column(name = CommentaryEventSchema.COL_BALL_SEQUENCE)
    private Integer ballSequence;

    /*
     * =========================================
     * COMMENTARY
     * =========================================
     */

    @Column(name = CommentaryEventSchema.COL_TEXT, nullable = false, length = DbLength.DESCRIPTION)
    private String text;

    @Column(name = CommentaryEventSchema.COL_SHORT_TEXT, length = DbLength.DESCRIPTION)
    private String shortText;

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    @Column(name = CommentaryEventSchema.COL_IS_PINNED, nullable = false)
    private boolean pinned;

    @Column(name = CommentaryEventSchema.COL_IS_ACTIVE, nullable = false)
    private boolean active;

    /*
     * =========================================
     * EXTERNAL REF
     * =========================================
     */

    @Column(name = CommentaryEventSchema.COL_EXTERNAL_REF_ID, nullable = false, unique = true, updatable = false)
    private UUID externalRefId;

    @PrePersist
    private void prePersist() {
        if (this.externalRefId == null) {
            this.externalRefId = UUID.randomUUID();
        }

        populateBallSnapshot();
        validateCommentaryEvent();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        populateBallSnapshot();
        validateCommentaryEvent();
    }

    public void updateText(String text, String shortText) {
        this.text = text;
        this.shortText = shortText;
    }

    public void pin() {
        this.pinned = true;
    }

    public void unpin() {
        this.pinned = false;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    private void populateBallSnapshot() {
        if (this.ballEvent == null) {
            return;
        }

        this.innings = this.ballEvent.getInnings();
        this.overNumber = this.ballEvent.getOverNumber();
        this.ballNumber = this.ballEvent.getBallNumber();
        this.ballSequence = this.ballEvent.getBallSequence();
    }

    private void validateCommentaryEvent() {
        if (this.match == null) {
            throw new IllegalStateException("Match is required");
        }

        if (this.text == null || this.text.isBlank()) {
            throw new IllegalStateException("Commentary text is required");
        }

        if (this.overNumber != null && this.overNumber < 0) {
            throw new IllegalStateException("Over number cannot be negative");
        }

        if (this.ballNumber != null && (this.ballNumber < 1 || this.ballNumber > 6)) {
            throw new IllegalStateException("Ball number must be between 1 and 6");
        }

        if (this.ballSequence != null && this.ballSequence < 1) {
            throw new IllegalStateException("Ball sequence must be positive");
        }

        this.text = this.text.trim();
        this.shortText = trim(this.shortText);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}