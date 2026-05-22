package com.scorestream.match.constant.schema;

public final class SuperOverSchema {

    private SuperOverSchema() {
    }

    public static final String TABLE_NAME = "super_overs";

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    public static final String COL_MATCH_ID = "match_id";

    public static final String COL_INNINGS_ID = "innings_id";

    /*
     * =========================================
     * TEAM SNAPSHOTS
     * =========================================
     */

    public static final String COL_BATTING_TEAM_ID = "batting_team_id";

    public static final String COL_BATTING_TEAM_NAME = "batting_team_name";

    public static final String COL_BOWLING_TEAM_ID = "bowling_team_id";

    public static final String COL_BOWLING_TEAM_NAME = "bowling_team_name";

    public static final String COL_WINNER_TEAM_ID = "winner_team_id";

    public static final String COL_WINNER_TEAM_NAME = "winner_team_name";

    /*
     * =========================================
     * SUPER OVER INFO
     * =========================================
     */

    public static final String COL_SUPER_OVER_NUMBER = "super_over_number";

    public static final String COL_RUNS = "runs";

    public static final String COL_WICKETS = "wickets";

    public static final String COL_BALLS = "balls";

    public static final String COL_RESULT_TEXT = "result_text";

    /*
     * =========================================
     * FLAGS / EXTERNAL
     * =========================================
     */

    public static final String COL_IS_COMPLETED = "is_completed";

    public static final String COL_IS_ACTIVE = "is_active";

    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";

    /*
     * =========================================
     * UNIQUE CONSTRAINTS
     * =========================================
     */

    public static final String UK_MATCH_SUPER_OVER = "uk_super_over_match_number";

    public static final String UK_EXTERNAL_REF_ID = "uk_super_over_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH = "idx_super_over_match";

    public static final String IDX_INNINGS = "idx_super_over_innings";

    public static final String IDX_BATTING_TEAM = "idx_super_over_batting_team";

    public static final String IDX_BOWLING_TEAM = "idx_super_over_bowling_team";

    public static final String IDX_WINNER_TEAM = "idx_super_over_winner_team";
}