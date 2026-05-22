package com.scorestream.match.constant.schema;

public final class ReviewEventSchema {

    private ReviewEventSchema() {
    }

    public static final String TABLE_NAME = "review_events";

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
     * TEAM SNAPSHOT
     * =========================================
     */

    public static final String COL_TEAM_ID = "team_id";
    public static final String COL_TEAM_NAME = "team_name";

    /*
     * =========================================
     * PLAYER SNAPSHOT
     * =========================================
     */

    public static final String COL_PLAYER_ID = "player_id";
    public static final String COL_PLAYER_NAME = "player_name";

    /*
     * =========================================
     * REVIEW DETAILS
     * =========================================
     */

    public static final String COL_TYPE = "type";
    public static final String COL_DECISION = "decision";
    public static final String COL_REASON = "reason";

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
     * FLAGS / EXTERNAL
     * =========================================
     */

    public static final String COL_IS_SUCCESSFUL = "is_successful";
    public static final String COL_IS_ACTIVE = "is_active";
    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";

    /*
     * =========================================
     * UNIQUE CONSTRAINTS
     * =========================================
     */

    public static final String UK_EXTERNAL_REF_ID =
            "uk_review_event_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH =
            "idx_review_event_match";

    public static final String IDX_INNINGS =
            "idx_review_event_innings";

    public static final String IDX_TEAM =
            "idx_review_event_team";

    public static final String IDX_PLAYER =
            "idx_review_event_player";

    public static final String IDX_DECISION =
            "idx_review_event_decision";
}