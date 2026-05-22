package com.scorestream.match.constant.schema;

public final class PenaltyEventSchema {

    private PenaltyEventSchema() {
    }

    public static final String TABLE_NAME = "penalty_events";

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
     * PENALTY DETAILS
     * =========================================
     */

    public static final String COL_TYPE = "type";
    public static final String COL_RUNS = "runs";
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

    public static final String COL_IS_ACTIVE = "is_active";
    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";

    /*
     * =========================================
     * UNIQUE CONSTRAINTS
     * =========================================
     */

    public static final String UK_EXTERNAL_REF_ID = "uk_penalty_event_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH = "idx_penalty_event_match";

    public static final String IDX_INNINGS = "idx_penalty_event_innings";

    public static final String IDX_TEAM = "idx_penalty_event_team";

    public static final String IDX_TYPE = "idx_penalty_event_type";
}