package com.scorestream.match.constant.schema;

public final class BallEventSchema {

    private BallEventSchema() {}

    public static final String TABLE_NAME = "ball_events";

    public static final String COL_MATCH_ID = "match_id";
    public static final String COL_INNINGS_ID = "innings_id";

    public static final String COL_STRIKER_ID = "striker_id";
    public static final String COL_NON_STRIKER_ID = "non_striker_id";
    public static final String COL_BOWLER_ID = "bowler_id";
    public static final String COL_DISMISSED_PLAYER_ID = "dismissed_player_id";
    public static final String COL_FIELDER_ID = "fielder_id";

    public static final String COL_OVER_NUMBER = "over_number";
    public static final String COL_BALL_NUMBER = "ball_number";
    public static final String COL_BALL_SEQUENCE = "ball_sequence";

    public static final String COL_BALL_TYPE = "ball_type";
    public static final String COL_EXTRA_TYPE = "extra_type";
    public static final String COL_WICKET_TYPE = "wicket_type";

    public static final String COL_BATSMAN_RUNS = "batsman_runs";
    public static final String COL_EXTRA_RUNS = "extra_runs";
    public static final String COL_TOTAL_RUNS = "total_runs";

    public static final String COL_IS_LEGAL_DELIVERY = "is_legal_delivery";
    public static final String COL_IS_WICKET = "is_wicket";
    public static final String COL_IS_BOUNDARY = "is_boundary";
    public static final String COL_IS_FREE_HIT = "is_free_hit";

    public static final String COL_COMMENTARY = "commentary";

    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";
    public static final String COL_VERSION = "version";

    public static final String UK_INNINGS_SEQUENCE =
            "uk_ball_events_innings_sequence";

    public static final String UK_EXTERNAL_REF_ID =
            "uk_ball_events_external_ref_id";

    public static final String IDX_MATCH = "idx_ball_events_match";
    public static final String IDX_INNINGS = "idx_ball_events_innings";
    public static final String IDX_BOWLER = "idx_ball_events_bowler";
    public static final String IDX_STRIKER = "idx_ball_events_striker";
    public static final String IDX_WICKET = "idx_ball_events_wicket";
}