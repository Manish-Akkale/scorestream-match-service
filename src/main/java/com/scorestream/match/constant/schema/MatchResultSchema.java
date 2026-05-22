package com.scorestream.match.constant.schema;

public final class MatchResultSchema {

    private MatchResultSchema() {
    }

    public static final String TABLE_NAME = "match_results";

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

    public static final String COL_WINNER_TEAM_ID = "winner_team_id";
    public static final String COL_WINNER_TEAM_NAME = "winner_team_name";

    public static final String COL_LOSER_TEAM_ID = "loser_team_id";
    public static final String COL_LOSER_TEAM_NAME = "loser_team_name";

    /*
     * =========================================
     * RESULT DETAILS
     * =========================================
     */

    public static final String COL_RESULT_TYPE = "result_type";
    public static final String COL_WIN_MARGIN_RUNS = "win_margin_runs";
    public static final String COL_WIN_MARGIN_WICKETS = "win_margin_wickets";
    public static final String COL_RESULT_TEXT = "result_text";
    public static final String COL_SHORT_RESULT_TEXT = "short_result_text";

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

    public static final String UK_MATCH_ID = "uk_match_result_match_id";

    public static final String UK_EXTERNAL_REF_ID = "uk_match_result_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH = "idx_match_result_match";

    public static final String IDX_WINNER_TEAM = "idx_match_result_winner_team";

    public static final String IDX_RESULT_TYPE = "idx_match_result_result_type";
}