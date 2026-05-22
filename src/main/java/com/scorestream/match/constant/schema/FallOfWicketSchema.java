package com.scorestream.match.constant.schema;

public final class FallOfWicketSchema {

    private FallOfWicketSchema() {}

    public static final String TABLE_NAME = "fall_of_wickets";

    public static final String COL_MATCH_ID = "match_id";
    public static final String COL_INNINGS_ID = "innings_id";
    public static final String COL_BALL_EVENT_ID = "ball_event_id";
    public static final String COL_TEAM_ID = "team_id";
    public static final String COL_DISMISSED_PLAYER_ID = "dismissed_player_id";

    public static final String COL_WICKET_NUMBER = "wicket_number";
    public static final String COL_TEAM_SCORE = "team_score";
    public static final String COL_OVER_TEXT = "over_text";
    public static final String COL_BALL_SEQUENCE = "ball_sequence";

    public static final String COL_DESCRIPTION = "description";

    public static final String COL_IS_ACTIVE = "is_active";
    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";
    public static final String COL_VERSION = "version";

    public static final String UK_INNINGS_WICKET_NUMBER =
            "uk_fow_innings_wicket_number";

    public static final String UK_BALL_EVENT =
            "uk_fow_ball_event";

    public static final String UK_EXTERNAL_REF_ID =
            "uk_fow_external_ref_id";

    public static final String IDX_MATCH = "idx_fow_match";
    public static final String IDX_INNINGS = "idx_fow_innings";
    public static final String IDX_TEAM = "idx_fow_team";
    public static final String IDX_DISMISSED_PLAYER = "idx_fow_dismissed_player";
}