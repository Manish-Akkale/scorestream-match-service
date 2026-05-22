package com.scorestream.match.constant.schema;

public final class InningsSchema {

    private InningsSchema() {
    }

    public static final String TABLE_NAME = "innings";

    /*
     * =========================================
     * MATCH
     * =========================================
     */

    public static final String COL_MATCH_ID = "match_id";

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
     * INNINGS INFO
     * =========================================
     */

    public static final String COL_INNINGS_NUMBER = "innings_number";
    public static final String COL_STATUS = "status";

    /*
     * =========================================
     * SCORE
     * =========================================
     */

    public static final String COL_RUNS = "runs";
    public static final String COL_WICKETS = "wickets";
    public static final String COL_OVERS = "overs";
    public static final String COL_BALLS = "balls";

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

    public static final String UK_MATCH_INNINGS_NUMBER =
            "uk_innings_match_innings_number";

    public static final String UK_EXTERNAL_REF_ID =
            "uk_innings_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH =
            "idx_innings_match";

    public static final String IDX_BATTING_TEAM =
            "idx_innings_batting_team";

    public static final String IDX_BOWLING_TEAM =
            "idx_innings_bowling_team";

    public static final String IDX_STATUS =
            "idx_innings_status";
}