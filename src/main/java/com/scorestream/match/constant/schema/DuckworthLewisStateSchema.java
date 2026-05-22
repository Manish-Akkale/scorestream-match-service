package com.scorestream.match.constant.schema;

public final class DuckworthLewisStateSchema {

    private DuckworthLewisStateSchema() {}

    public static final String TABLE_NAME = "duckworth_lewis_states";

    public static final String COL_MATCH_ID = "match_id";
    public static final String COL_INNINGS_ID = "innings_id";

    public static final String COL_ORIGINAL_OVERS = "original_overs";
    public static final String COL_REVISED_OVERS = "revised_overs";

    public static final String COL_ORIGINAL_TARGET = "original_target";
    public static final String COL_REVISED_TARGET = "revised_target";

    public static final String COL_RESOURCES_REMAINING =
            "resources_remaining";

    public static final String COL_INTERRUPTION_REASON =
            "interruption_reason";

    public static final String COL_INTERRUPTION_TIME =
            "interruption_time";

    public static final String COL_RESUMPTION_TIME =
            "resumption_time";

    public static final String COL_DESCRIPTION = "description";

    public static final String COL_IS_ACTIVE = "is_active";
    public static final String COL_IS_APPLIED = "is_applied";

    public static final String COL_EXTERNAL_REF_ID =
            "external_ref_id";

    public static final String COL_VERSION = "version";

    public static final String UK_MATCH_INNINGS =
            "uk_dls_match_innings";

    public static final String UK_EXTERNAL_REF_ID =
            "uk_dls_external_ref_id";

    public static final String IDX_MATCH =
            "idx_dls_match";

    public static final String IDX_INNINGS =
            "idx_dls_innings";

    public static final String IDX_INTERRUPTION_REASON =
            "idx_dls_interruption_reason";
}