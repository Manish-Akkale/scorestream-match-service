package com.scorestream.match.constant.schema;

public final class InjuryEventSchema {

    private InjuryEventSchema() {}

    public static final String TABLE_NAME = "injury_events";

    public static final String COL_MATCH_ID = "match_id";
    public static final String COL_INNINGS_ID = "innings_id";
    public static final String COL_BALL_EVENT_ID = "ball_event_id";

    public static final String COL_PLAYER_ID = "player_id";
    public static final String COL_TEAM_ID = "team_id";

    public static final String COL_SEVERITY = "severity";
    public static final String COL_STATUS = "status";

    public static final String COL_BODY_PART = "body_part";
    public static final String COL_DESCRIPTION = "description";

    public static final String COL_OVER_TEXT = "over_text";
    public static final String COL_BALL_SEQUENCE = "ball_sequence";

    public static final String COL_IS_ACTIVE = "is_active";
    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";
    public static final String COL_VERSION = "version";

    public static final String UK_EXTERNAL_REF_ID =
            "uk_injury_event_external_ref_id";

    public static final String IDX_MATCH = "idx_injury_event_match";
    public static final String IDX_INNINGS = "idx_injury_event_innings";
    public static final String IDX_PLAYER = "idx_injury_event_player";
    public static final String IDX_TEAM = "idx_injury_event_team";
    public static final String IDX_STATUS = "idx_injury_event_status";
}