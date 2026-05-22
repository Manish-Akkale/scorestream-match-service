package com.scorestream.match.constant.schema;

public final class PowerplaySchema {

    private PowerplaySchema() {
    }

    public static final String TABLE_NAME = "powerplays";

    /*
     * =========================================
     * MATCH / INNINGS
     * =========================================
     */

    public static final String COL_MATCH_ID = "match_id";
    public static final String COL_INNINGS_ID = "innings_id";

    /*
     * =========================================
     * POWERPLAY INFO
     * =========================================
     */

    public static final String COL_TYPE = "type";
    public static final String COL_START_OVER = "start_over";
    public static final String COL_END_OVER = "end_over";
    public static final String COL_RUNS = "runs";
    public static final String COL_WICKETS = "wickets";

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

    public static final String UK_INNINGS_POWERPLAY_TYPE =
            "uk_powerplay_innings_type";

    public static final String UK_EXTERNAL_REF_ID =
            "uk_powerplay_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH =
            "idx_powerplay_match";

    public static final String IDX_INNINGS =
            "idx_powerplay_innings";

    public static final String IDX_TYPE =
            "idx_powerplay_type";
}