package com.scorestream.match.constant.schema;

public final class MatchAwardSchema {

    private MatchAwardSchema() {
    }

    public static final String TABLE_NAME = "match_awards";

    /*
     * =========================================
     * MATCH
     * =========================================
     */

    public static final String COL_MATCH_ID = "match_id";

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    public static final String COL_TEAM_ID = "team_id";

    public static final String COL_TEAM_NAME = "team_name";

    /*
     * =========================================
     * PLAYER SNAPSHOT
     * =========================================
     */

    public static final String COL_MATCH_PLAYER_ID = "match_player_id";

    public static final String COL_PLAYER_ID = "player_id";

    public static final String COL_PLAYER_NAME = "player_name";

    /*
     * =========================================
     * AWARD DETAILS
     * =========================================
     */

    public static final String COL_AWARD_TYPE = "award_type";

    public static final String COL_TITLE = "title";

    public static final String COL_DESCRIPTION = "description";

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

    public static final String UK_MATCH_AWARD_TYPE = "uk_match_award_type";

    public static final String UK_EXTERNAL_REF_ID = "uk_match_award_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH = "idx_match_award_match";

    public static final String IDX_TEAM = "idx_match_award_team";

    public static final String IDX_PLAYER = "idx_match_award_player";

    public static final String IDX_AWARD_TYPE = "idx_match_award_type";
}