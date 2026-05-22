package com.scorestream.match.constant.schema;

public final class PlayerFieldingScorecardSchema {

    private PlayerFieldingScorecardSchema() {
    }

    public static final String TABLE_NAME =
            "player_fielding_scorecards";

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    public static final String COL_MATCH_ID =
            "match_id";

    public static final String COL_INNINGS_ID =
            "innings_id";

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    public static final String COL_TEAM_ID =
            "team_id";

    public static final String COL_TEAM_NAME =
            "team_name";

    /*
     * =========================================
     * FIELDER SNAPSHOT
     * =========================================
     */

    public static final String COL_FIELDER_ID =
            "fielder_id";

    public static final String COL_FIELDER_NAME =
            "fielder_name";

    /*
     * =========================================
     * FIELDING STATS
     * =========================================
     */

    public static final String COL_CATCHES =
            "catches";

    public static final String COL_RUN_OUTS =
            "run_outs";

    public static final String COL_STUMPINGS =
            "stumpings";

    public static final String COL_DIRECT_HITS =
            "direct_hits";

    public static final String COL_ASSISTED_RUN_OUTS =
            "assisted_run_outs";

    /*
     * =========================================
     * FLAGS / EXTERNAL
     * =========================================
     */

    public static final String COL_IS_ACTIVE =
            "is_active";

    public static final String COL_EXTERNAL_REF_ID =
            "external_ref_id";

    /*
     * =========================================
     * UNIQUE CONSTRAINTS
     * =========================================
     */

    public static final String UK_INNINGS_FIELDER =
            "uk_fielding_scorecard_innings_fielder";

    public static final String UK_EXTERNAL_REF_ID =
            "uk_fielding_scorecard_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH =
            "idx_fielding_scorecard_match";

    public static final String IDX_INNINGS =
            "idx_fielding_scorecard_innings";

    public static final String IDX_TEAM =
            "idx_fielding_scorecard_team";

    public static final String IDX_FIELDER =
            "idx_fielding_scorecard_fielder";
}