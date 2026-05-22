package com.scorestream.match.constant.schema;

public final class MatchStateSchema {

    private MatchStateSchema() {
    }

    public static final String TABLE_NAME = "match_states";

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    public static final String COL_MATCH_ID = "match_id";
    public static final String COL_CURRENT_INNINGS_ID = "current_innings_id";

    /*
     * =========================================
     * TEAM SNAPSHOTS
     * =========================================
     */

    public static final String COL_BATTING_TEAM_ID = "batting_team_id";
    public static final String COL_BATTING_TEAM_NAME = "batting_team_name";

    public static final String COL_BOWLING_TEAM_ID = "bowling_team_id";
    public static final String COL_BOWLING_TEAM_NAME = "bowling_team_name";

    /*
     * =========================================
     * CURRENT PLAYERS
     * =========================================
     */

    public static final String COL_STRIKER_ID = "striker_id";
    public static final String COL_NON_STRIKER_ID = "non_striker_id";
    public static final String COL_BOWLER_ID = "bowler_id";

    /*
     * =========================================
     * SCORE STATE
     * =========================================
     */

    public static final String COL_CURRENT_OVER = "current_over";
    public static final String COL_CURRENT_BALL = "current_ball";
    public static final String COL_TOTAL_RUNS = "total_runs";
    public static final String COL_TOTAL_WICKETS = "total_wickets";
    public static final String COL_PHASE = "phase";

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

    public static final String UK_MATCH_ID = "uk_match_state_match_id";

    public static final String UK_EXTERNAL_REF_ID = "uk_match_state_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH = "idx_match_state_match";

    public static final String IDX_INNINGS = "idx_match_state_innings";

    public static final String IDX_PHASE = "idx_match_state_phase";

    public static final String IDX_BATTING_TEAM = "idx_match_state_batting_team";

    public static final String IDX_BOWLING_TEAM = "idx_match_state_bowling_team";
}