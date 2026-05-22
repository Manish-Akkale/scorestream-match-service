package com.scorestream.match.constant.schema;

public final class MatchTimelineSchema {

    private MatchTimelineSchema() {}

    public static final String TABLE_NAME = "match_timelines";

    public static final String COL_MATCH_ID = "match_id";
    public static final String COL_INNINGS_ID = "innings_id";
    public static final String COL_BALL_EVENT_ID = "ball_event_id";

    public static final String COL_EVENT_TYPE = "event_type";
    public static final String COL_TITLE = "title";
    public static final String COL_DESCRIPTION = "description";

    public static final String COL_OVER_TEXT = "over_text";
    public static final String COL_BALL_SEQUENCE = "ball_sequence";
    public static final String COL_DISPLAY_ORDER = "display_order";

    public static final String COL_IS_KEY_EVENT = "is_key_event";
    public static final String COL_IS_ACTIVE = "is_active";

    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";
    public static final String COL_VERSION = "version";

    public static final String UK_EXTERNAL_REF_ID =
            "uk_match_timeline_external_ref_id";

    public static final String IDX_MATCH = "idx_match_timeline_match";
    public static final String IDX_INNINGS = "idx_match_timeline_innings";
    public static final String IDX_EVENT_TYPE = "idx_match_timeline_event_type";
    public static final String IDX_BALL_SEQUENCE = "idx_match_timeline_ball_sequence";
}