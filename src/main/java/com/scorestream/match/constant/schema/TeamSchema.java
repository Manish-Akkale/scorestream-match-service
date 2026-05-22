package com.scorestream.match.constant.schema;

public final class TeamSchema {

    private TeamSchema() {
        throw new IllegalStateException("Utility class");
    }

    /*
     * =========================================
     * TABLE
     * =========================================
     */

    public static final String TABLE_NAME = "teams";

    /*
     * =========================================
     * CONSTRAINTS
     * =========================================
     */

    public static final String UK_NAME = "uk_team_name";

    public static final String UK_SHORT_NAME = "uk_team_short_name";

    public static final String UK_EXTERNAL_REF_ID = "uk_team_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_ACTIVE = "idx_team_active";

    public static final String IDX_TYPE = "idx_team_type";

    public static final String IDX_COUNTRY = "idx_team_country";

    /*
     * =========================================
     * COLUMNS
     * =========================================
     */

    public static final String COL_NAME = "name";

    public static final String COL_SHORT_NAME = "short_name";

    public static final String COL_TEAM_TYPE = "team_type";

    public static final String COL_COUNTRY = "country";

    public static final String COL_LOGO_URL = "logo_url";

    public static final String COL_PRIMARY_COLOR = "primary_color";

    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";

    public static final String COL_IS_ACTIVE = "is_active";

    public static final String COL_VERSION = "version";
}