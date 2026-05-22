package com.scorestream.match.constant.schema;

public final class PlayerBowlingScorecardSchema {

    private PlayerBowlingScorecardSchema() {
    }

    public static final String TABLE_NAME = "player_bowling_scorecards";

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
     * BOWLER SNAPSHOT
     * =========================================
     */

    public static final String COL_BOWLER_ID = "bowler_id";
    public static final String COL_BOWLER_NAME = "bowler_name";

    /*
     * =========================================
     * STATUS
     * =========================================
     */

    public static final String COL_STATUS = "status";

    /*
     * =========================================
     * BOWLING STATS
     * =========================================
     */

    public static final String COL_OVERS = "overs";
    public static final String COL_BALLS = "balls";
    public static final String COL_MAIDENS = "maidens";
    public static final String COL_RUNS_CONCEDED = "runs_conceded";
    public static final String COL_WICKETS = "wickets";
    public static final String COL_DOT_BALLS = "dot_balls";
    public static final String COL_WIDES = "wides";
    public static final String COL_NO_BALLS = "no_balls";
    public static final String COL_ECONOMY = "economy";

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

    public static final String UK_INNINGS_BOWLER = "uk_bowling_scorecard_innings_bowler";

    public static final String UK_EXTERNAL_REF_ID = "uk_bowling_scorecard_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH = "idx_bowling_scorecard_match";

    public static final String IDX_INNINGS = "idx_bowling_scorecard_innings";

    public static final String IDX_TEAM = "idx_bowling_scorecard_team";

    public static final String IDX_BOWLER = "idx_bowling_scorecard_bowler";

    public static final String IDX_STATUS = "idx_bowling_scorecard_status";
}