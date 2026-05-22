package com.scorestream.match.constant.schema;

public final class PartnershipSchema {

    private PartnershipSchema() {
    }

    public static final String TABLE_NAME = "partnerships";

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
     * BATSMEN
     * =========================================
     */

    public static final String COL_BATSMAN_ONE_ID = "batsman_one_id";
    public static final String COL_BATSMAN_ONE_NAME = "batsman_one_name";

    public static final String COL_BATSMAN_TWO_ID = "batsman_two_id";
    public static final String COL_BATSMAN_TWO_NAME = "batsman_two_name";

    /*
     * =========================================
     * PARTNERSHIP INFO
     * =========================================
     */

    public static final String COL_WICKET_NUMBER = "wicket_number";

    public static final String COL_RUNS = "runs";
    public static final String COL_BALLS = "balls";

    public static final String COL_BATSMAN_ONE_RUNS = "batsman_one_runs";
    public static final String COL_BATSMAN_ONE_BALLS = "batsman_one_balls";

    public static final String COL_BATSMAN_TWO_RUNS = "batsman_two_runs";
    public static final String COL_BATSMAN_TWO_BALLS = "batsman_two_balls";

    public static final String COL_START_BALL_SEQUENCE = "start_ball_sequence";
    public static final String COL_END_BALL_SEQUENCE = "end_ball_sequence";

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    public static final String COL_IS_UNBROKEN = "is_unbroken";
    public static final String COL_IS_ACTIVE = "is_active";

    /*
     * =========================================
     * EXTERNAL
     * =========================================
     */

    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";

    /*
     * =========================================
     * UNIQUE CONSTRAINTS
     * =========================================
     */

    public static final String UK_INNINGS_WICKET = "uk_partnership_innings_wicket";

    public static final String UK_EXTERNAL_REF_ID = "uk_partnership_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH = "idx_partnership_match";

    public static final String IDX_INNINGS = "idx_partnership_innings";

    public static final String IDX_TEAM = "idx_partnership_team";

    public static final String IDX_BATSMAN_ONE = "idx_partnership_batsman_one";

    public static final String IDX_BATSMAN_TWO = "idx_partnership_batsman_two";

    public static final String IDX_ACTIVE = "idx_partnership_active";
}