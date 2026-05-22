package com.scorestream.match.constant.schema;

public final class TossResultSchema {

    private TossResultSchema() {
    }

    public static final String TABLE_NAME = "toss_results";

    public static final String COL_MATCH_ID = "match_id";

    public static final String COL_TOSS_WINNER_TEAM_ID = "toss_winner_team_id";
    public static final String COL_TOSS_WINNER_TEAM_NAME = "toss_winner_team_name";

    public static final String COL_DECISION = "decision";
    public static final String COL_DESCRIPTION = "description";

    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";

    public static final String UK_MATCH_ID = "uk_toss_result_match_id";
    public static final String UK_EXTERNAL_REF_ID = "uk_toss_result_external_ref_id";

    public static final String IDX_MATCH = "idx_toss_result_match";
    public static final String IDX_TOSS_WINNER_TEAM = "idx_toss_result_winner_team";
}