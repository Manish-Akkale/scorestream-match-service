package com.scorestream.match.constant.schema;

public final class CommentaryEventSchema {

    private CommentaryEventSchema() {
    }

    public static final String TABLE_NAME = "commentary_events";

    /*
     * =========================================
     * MATCH / INNINGS / BALL
     * =========================================
     */

    public static final String COL_MATCH_ID = "match_id";
    public static final String COL_INNINGS_ID = "innings_id";
    public static final String COL_BALL_EVENT_ID = "ball_event_id";

    /*
     * =========================================
     * BALL SNAPSHOT
     * =========================================
     */

    public static final String COL_OVER_NUMBER = "over_number";
    public static final String COL_BALL_NUMBER = "ball_number";
    public static final String COL_BALL_SEQUENCE = "ball_sequence";

    /*
     * =========================================
     * COMMENTARY
     * =========================================
     */

    public static final String COL_TEXT = "text";
    public static final String COL_SHORT_TEXT = "short_text";

    /*
     * =========================================
     * FLAGS / EXTERNAL
     * =========================================
     */

    public static final String COL_IS_PINNED = "is_pinned";
    public static final String COL_IS_ACTIVE = "is_active";
    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";

    /*
     * =========================================
     * UNIQUE CONSTRAINTS
     * =========================================
     */

    public static final String UK_EXTERNAL_REF_ID = "uk_commentary_event_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH = "idx_commentary_event_match";

    public static final String IDX_INNINGS = "idx_commentary_event_innings";

    public static final String IDX_BALL_EVENT = "idx_commentary_event_ball_event";

    public static final String IDX_BALL_SEQUENCE = "idx_commentary_event_ball_sequence";
}