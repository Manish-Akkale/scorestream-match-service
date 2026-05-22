package com.scorestream.match.constant.schema;

public final class PlayerBattingScorecardSchema {

    private PlayerBattingScorecardSchema() {
    }

    public static final String TABLE_NAME = "player_batting_scorecards";

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    public static final String COL_MATCH_ID = "match_id";
    public static final String COL_INNINGS_ID = "innings_id";

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    public static final String COL_TEAM_ID = "team_id";
    public static final String COL_TEAM_NAME = "team_name";

    /*
     * =========================================
     * BATTER SNAPSHOT
     * =========================================
     */

    public static final String COL_BATTER_ID = "batter_id";
    public static final String COL_BATTER_NAME = "batter_name";

    /*
     * =========================================
     * DISMISSAL SNAPSHOT
     * =========================================
     */

    public static final String COL_BOWLER_ID = "bowler_id";
    public static final String COL_BOWLER_NAME = "bowler_name";
    public static final String COL_FIELDER_ID = "fielder_id";
    public static final String COL_FIELDER_NAME = "fielder_name";
    public static final String COL_DISMISSAL_TYPE = "dismissal_type";

    /*
     * =========================================
     * STATUS
     * =========================================
     */

    public static final String COL_STATUS = "status";

    /*
     * =========================================
     * BATTING STATS
     * =========================================
     */

    public static final String COL_RUNS = "runs";
    public static final String COL_BALLS = "balls";
    public static final String COL_FOURS = "fours";
    public static final String COL_SIXES = "sixes";
    public static final String COL_DOT_BALLS = "dot_balls";
    public static final String COL_STRIKE_RATE = "strike_rate";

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

    public static final String UK_INNINGS_BATTER = "uk_batting_scorecard_innings_batter";

    public static final String UK_EXTERNAL_REF_ID = "uk_batting_scorecard_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH = "idx_batting_scorecard_match";

    public static final String IDX_INNINGS = "idx_batting_scorecard_innings";

    public static final String IDX_TEAM = "idx_batting_scorecard_team";

    public static final String IDX_BATTER = "idx_batting_scorecard_batter";

    public static final String IDX_STATUS = "idx_batting_scorecard_status";
}