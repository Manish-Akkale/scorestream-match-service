package com.scorestream.match.constant.schema;

public final class MatchSchema {

    private MatchSchema() {
    }

    public static final String TABLE_NAME = "matches";

    /*
     * =========================================
     * EXTERNAL SERVICE SNAPSHOTS
     * =========================================
     */

    public static final String COL_SERIES_ID = "series_id";
    public static final String COL_SERIES_NAME = "series_name";

    public static final String COL_VENUE_ID = "venue_id";
    public static final String COL_VENUE_NAME = "venue_name";

    public static final String COL_HOME_TEAM_ID = "home_team_id";
    public static final String COL_HOME_TEAM_NAME = "home_team_name";

    public static final String COL_AWAY_TEAM_ID = "away_team_id";
    public static final String COL_AWAY_TEAM_NAME = "away_team_name";

    /*
     * =========================================
     * MATCH INFORMATION
     * =========================================
     */

    public static final String COL_MATCH_NUMBER = "match_number";
    public static final String COL_TITLE = "title";
    public static final String COL_START_TIME = "start_time";
    public static final String COL_STATUS = "status";

    /*
     * =========================================
     * TOSS SNAPSHOT
     * =========================================
     */

    public static final String COL_TOSS_WINNER_TEAM_ID = "toss_winner_team_id";
    public static final String COL_TOSS_WINNER_TEAM_NAME = "toss_winner_team_name";
    public static final String COL_TOSS_DECISION = "toss_decision";

    /*
     * =========================================
     * RESULT SNAPSHOT
     * =========================================
     */

    public static final String COL_WINNER_TEAM_ID = "winner_team_id";
    public static final String COL_WINNER_TEAM_NAME = "winner_team_name";
    public static final String COL_RESULT_TEXT = "result_text";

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

    public static final String UK_EXTERNAL_REF_ID = "uk_match_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_SERIES = "idx_match_series";
    public static final String IDX_VENUE = "idx_match_venue";
    public static final String IDX_HOME_TEAM = "idx_match_home_team";
    public static final String IDX_AWAY_TEAM = "idx_match_away_team";
    public static final String IDX_STATUS = "idx_match_status";
    public static final String IDX_START_TIME = "idx_match_start_time";
}