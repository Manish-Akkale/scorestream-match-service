package com.scorestream.match.constant.schema;

public final class PitchReportSchema {

    private PitchReportSchema() {}

    public static final String TABLE_NAME = "pitch_reports";

    public static final String COL_MATCH_ID = "match_id";
    public static final String COL_VENUE_ID = "venue_id";

    public static final String COL_PITCH_TYPE = "pitch_type";
    public static final String COL_SURFACE_CONDITION = "surface_condition";
    public static final String COL_GRASS_COVER = "grass_cover";
    public static final String COL_CRACKS = "cracks";
    public static final String COL_MOISTURE = "moisture";

    public static final String COL_AVERAGE_FIRST_INNINGS_SCORE =
            "average_first_innings_score";

    public static final String COL_BATTING_ADVANTAGE = "batting_advantage";
    public static final String COL_BOWLING_ADVANTAGE = "bowling_advantage";
    public static final String COL_SPIN_ADVANTAGE = "spin_advantage";
    public static final String COL_PACE_ADVANTAGE = "pace_advantage";

    public static final String COL_REPORT_TEXT = "report_text";
    public static final String COL_EXPERT_NAME = "expert_name";

    public static final String COL_IS_ACTIVE = "is_active";
    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";
    public static final String COL_VERSION = "version";

    public static final String UK_MATCH = "uk_pitch_report_match";
    public static final String UK_EXTERNAL_REF_ID =
            "uk_pitch_report_external_ref_id";

    public static final String IDX_MATCH = "idx_pitch_report_match";
    public static final String IDX_VENUE = "idx_pitch_report_venue";
    public static final String IDX_PITCH_TYPE = "idx_pitch_report_pitch_type";
}